"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function Fixas() {
  const [bills, setBills] = useState<any[]>([]);
  const [month] = useState(new Date().toISOString().slice(0,7));
  const load = ()=> apiClient('/fixed-bills').then(setBills).catch(console.error);
  useEffect(load,[]);
  const create = async()=>{await apiClient('/fixed-bills',{method:'POST',body:JSON.stringify({name:'Conta fixa',amount:100,dueDay:5,startDate:new Date().toISOString().slice(0,10)})});load();};
  return <div className="space-y-3"><h1 className="text-2xl">Contas Fixas</h1><button onClick={create}>Nova conta fixa</button><ul className="bg-white p-3 rounded">{bills.map(b=><li key={b.id}>{b.name} - {b.amount}</li>)}</ul><button onClick={async()=>{const payments = await apiClient(`/fixed-bills/payments?month=${month}`);alert(`Pagamentos: ${payments.length}`);}}>Ver pagamentos do mês</button></div>;
}
