"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function Orcamentos() {
  const [month, setMonth] = useState(new Date().toISOString().slice(0,7));
  const [budgets, setBudgets] = useState<any[]>([]);
  const load = ()=> apiClient(`/budgets?month=${month}`).then(setBudgets).catch(console.error);
  useEffect(load,[month]);
  return <div className="space-y-3"><h1 className="text-2xl">Orçamentos</h1><input type="month" value={month} onChange={e=>setMonth(e.target.value)} /><button onClick={async()=>{const cats = await apiClient('/categories'); if(cats[0]) { await apiClient('/budgets',{method:'POST',body:JSON.stringify({month,categoryId:cats[0].id,plannedAmount:500})}); load(); }}}>Adicionar orçamento para primeira categoria</button><ul className="bg-white p-3 rounded">{budgets.map(b=><li key={b.id}>{b.month} - {b.plannedAmount}</li>)}</ul></div>;
}
