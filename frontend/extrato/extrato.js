// Mock data generator (simulate many transactions)
function genMockTransactions(n){
  const arr = [];
  const now = new Date();
  for (let i=0;i<n;i++){
    const daysAgo = Math.floor(Math.random()*90);
    const d = new Date(now);
    d.setDate(now.getDate() - daysAgo);
    const dateStr = d.toISOString().slice(0,10);
    const amount = Math.round((Math.random()*20000 + (Math.random()<0.02?5000:0))*100)/100;
    arr.push({
      id: i+1,
      date: dateStr,
      desc: Math.random()<0.5 ? 'Compra' : 'Transferência',
      amount: amount
    });
  }
  return arr.sort((a,b)=> b.date.localeCompare(a.date)).slice(0,500); // limit for performance
}

const transactions = genMockTransactions(300); // generate 300 items

function formatBRL(v){
  return v.toLocaleString('pt-BR',{style:'currency',currency:'BRL'});
}

function render(trans){
  const ul = document.getElementById('transactions');
  ul.innerHTML = '';
  const frag = document.createDocumentFragment();
  trans.forEach(t=>{
    const li = document.createElement('li');
    li.className = 'transaction';
    if (t.amount >= 5000) li.classList.add('highlight');
    li.innerHTML = `
      <div class="meta">
        <div class="desc">${t.desc}</div>
        <small class="date">${t.date}</small>
      </div>
      <div class="amount">${formatBRL(t.amount)}</div>
    `;
    frag.appendChild(li);
  });
  ul.appendChild(frag);
  const balance = transactions.reduce((s,x)=>s+x.amount,0);
  document.getElementById('balance').textContent = formatBRL(balance);
  document.getElementById('count').textContent = trans.length + ' transações mostradas';
}

document.getElementById('btnFilter').addEventListener('click',()=>{
  const from = document.getElementById('from').value;
  const to = document.getElementById('to').value;
  let filtered = transactions;
  if (from) filtered = filtered.filter(t => t.date >= from);
  if (to) filtered = filtered.filter(t => t.date <= to);
  render(filtered);
});

document.getElementById('btnReset').addEventListener('click',()=>{
  document.getElementById('from').value = '';
  document.getElementById('to').value = '';
  render(transactions);
});

// initial render
render(transactions);
