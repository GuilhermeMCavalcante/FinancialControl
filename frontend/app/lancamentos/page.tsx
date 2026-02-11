"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function Lancamentos() {
  const [month, setMonth] = useState(new Date().toISOString().slice(0,7));
  const [items, setItems] = useState<any[]>([]);
  const [description, setDescription] = useState("");
  const [amount, setAmount] = useState("0");
  const [kind, setKind] = useState("VARIAVEL");
  const load = ()=> apiClient(`/transactions?month=${month}`).then(setItems).catch(console.error);
  useEffect(load,[month]);
  const create = async()=>{await apiClient('/transactions',{method:'POST',body:JSON.stringify({date:new Date().toISOString().slice(0,10),description,amount:Number(amount),kind})});setDescription('');load();};
  return <div className="space-y-3"><h1 className="text-2xl">Lançamentos</h1><input type="month" value={month} onChange={e=>setMonth(e.target.value)} /><div className="bg-white p-3 rounded space-x-2"><input placeholder="Descrição" value={description} onChange={e=>setDescription(e.target.value)} /><input value={amount} onChange={e=>setAmount(e.target.value)} /><select value={kind} onChange={e=>setKind(e.target.value)}><option>RECEITA</option><option>FIXA</option><option>VARIAVEL</option></select><button onClick={create}>Salvar</button></div><ul className="bg-white p-3 rounded">{items.map(i=><li key={i.id}>{i.date} - {i.description} - {i.amount}</li>)}</ul></div>;
}
