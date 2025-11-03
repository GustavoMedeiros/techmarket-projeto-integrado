-- Procedure para MySQL que calcula saldo e lista últimas 10 transações de uma conta no período
DROP PROCEDURE IF EXISTS calcula_saldo_e_ultimas;
DELIMITER //
CREATE PROCEDURE calcula_saldo_e_ultimas(
  IN p_account_id BIGINT,
  IN p_start_date DATE,
  IN p_end_date DATE
)
BEGIN
  DECLARE v_balance DECIMAL(18,2);

  SELECT
    COALESCE(SUM(CASE WHEN to_account_id = p_account_id THEN amount ELSE 0 END),0)
    - COALESCE(SUM(CASE WHEN from_account_id = p_account_id THEN amount ELSE 0 END),0)
  INTO v_balance
  FROM transactions
  WHERE (p_start_date IS NULL OR DATE(created_at) >= p_start_date)
    AND (p_end_date IS NULL OR DATE(created_at) <= p_end_date);

  SELECT v_balance AS saldo;

  SELECT id, operation_code AS operationCode, from_account_id, to_account_id, amount, created_at, status
  FROM transactions
  WHERE (from_account_id = p_account_id OR to_account_id = p_account_id)
    AND (p_start_date IS NULL OR DATE(created_at) >= p_start_date)
    AND (p_end_date IS NULL OR DATE(created_at) <= p_end_date)
  ORDER BY created_at DESC
  LIMIT 10;
END;
//
DELIMITER ;
