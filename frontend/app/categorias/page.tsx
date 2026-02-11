"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function Categorias() {
  const [items, setItems] = useState<any[]>([]);
  const [name, setName] = useState('');
  const [type, setType] = useState('VARIAVEL');
  const load = ()=> apiClient('/categories').then(setItems).catch(console.error);
  useEffect(load,[]);
  return <div className="space-y-3"><h1 className="text-2xl">Categorias</h1><div className="bg-white p-3 rounded space-x-2"><input value={name} onChange={e=>setName(e.target.value)} /><select value={type} onChange={e=>setType(e.target.value)}><option>RECEITA</option><option>FIXA</option><option>VARIAVEL</option><option>CARTAO</option></select><button onClick={async()=>{await apiClient('/categories',{method:'POST',body:JSON.stringify({name,type})});setName('');load();}}>Criar</button></div><ul className="bg-white p-3 rounded">{items.map(c=><li key={c.id}>{c.name} ({c.type})</li>)}</ul></div>;
}
