"use client";
import { useEffect, useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function DashboardPage() {
  const [month, setMonth] = useState(new Date().toISOString().slice(0,7));
  const [data, setData] = useState<any>(null);

  useEffect(() => { apiClient(`/dashboard?month=${month}`).then(setData).catch(console.error); }, [month]);

  return <div className="space-y-4"><h1 className="text-2xl">Dashboard</h1><input type="month" value={month} onChange={e=>setMonth(e.target.value)} />
    <div className="grid grid-cols-2 md:grid-cols-5 gap-2">{["receitas","fixas","variaveis","cartao","saldo"].map(k => <div key={k} className="bg-white p-3 rounded"><p className="text-xs uppercase">{k}</p><p>{data?.[k] ?? "-"}</p></div>)}</div>
    <div className="bg-white p-3 rounded"><h2 className="font-semibold">Resumo por categoria</h2>{data?.categories?.map((c:any)=><p key={c.category}>{c.category}: planejado {c.planned} / atual {c.actual}</p>)}</div>
  </div>;
}
