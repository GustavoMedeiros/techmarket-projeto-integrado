function onlyDigits(str){ return (str||'').replace(/\D/g,''); }

// Valida CPF (algoritmo)
function validaCPF(cpfRaw){
  const cpf = onlyDigits(cpfRaw);
  if (cpf.length !== 11) return false;
  if (/^(\d)\1+$/.test(cpf)) return false;
  const nums = cpf.split('').map(n=>parseInt(n,10));
  let sum = 0;
  for (let i=0;i<9;i++) sum += nums[i] * (10 - i);
  let d1 = 11 - (sum % 11);
  if (d1 >= 10) d1 = 0;
  if (d1 !== nums[9]) return false;
  sum = 0;
  for (let i=0;i<10;i++) sum += nums[i] * (11 - i);
  let d2 = 11 - (sum % 11);
  if (d2 >= 10) d2 = 0;
  return d2 === nums[10];
}

// Valida data de nascimento (idade minima 18)
function validaNascimento(dateStr){
  if (!dateStr) return false;
  const d = new Date(dateStr + 'T00:00:00');
  if (isNaN(d)) return false;
  const hoje = new Date();
  let idade = hoje.getFullYear() - d.getFullYear();
  const m = hoje.getMonth() - d.getMonth();
  if (m < 0 || (m === 0 && hoje.getDate() < d.getDate())) idade--;
  return idade >= 18;
}

// Valida telefone (10 ou 11 dígitos)
function validaTelefone(phoneRaw){
  const p = onlyDigits(phoneRaw);
  return p.length === 10 || p.length === 11;
}

document.getElementById('cadForm').addEventListener('submit', function(e){
  e.preventDefault();
  const cpf = document.getElementById('cpf').value;
  const birth = document.getElementById('birth').value;
  const phone = document.getElementById('phone').value;
  const errors = [];

  if (!validaCPF(cpf)) errors.push('CPF inválido (11 dígitos, verificador correto).');
  if (!validaNascimento(birth)) errors.push('Data de nascimento inválida ou menor de 18 anos.');
  if (!validaTelefone(phone)) errors.push('Telefone inválido (10 ou 11 dígitos).');

  const errDiv = document.getElementById('errors');
  if (errors.length) {
    errDiv.innerHTML = '<ul><li>' + errors.join('</li><li>') + '</li></ul>';
    return;
  }
  errDiv.textContent = '';
  alert('Validações OK — formulário pronto para envio.');
});
