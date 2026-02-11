"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function Cartao() {
  const [month, setMonth] = useState(new Date().toISOString().slice(0,7));
  const [invoices, setInvoices] = useState<any[]>([]);
  const load = ()=> apiClient(`/credit/invoices?month=${month}`).then(setInvoices).catch(console.error);
  useEffect(load,[month]);
  const createInvoice = async()=>{await apiClient('/credit/invoices',{method:'POST',body:JSON.stringify({month,dueDate:new Date().toISOString().slice(0,10)})});load();};
  return <div className="space-y-3"><h1 className="text-2xl">Cartão</h1><input type="month" value={month} onChange={e=>setMonth(e.target.value)} /><button onClick={createInvoice}>Criar Fatura</button><div className="space-y-2">{invoices.map(inv=><div key={inv.id} className="bg-white p-3 rounded"><p>{inv.month} - {inv.status}</p><button onClick={async()=>{await apiClient(`/credit/invoices/${inv.id}/transactions`,{method:'POST',body:JSON.stringify({date:new Date().toISOString().slice(0,10),description:'Nova compra',amount:50,paidStatus:false})});alert('Transação adicionada');}}>Adicionar transação</button></div>)}</div></div>;
}
