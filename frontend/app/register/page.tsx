"use client";
import { useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function RegisterPage() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [msg, setMsg] = useState("");

  async function submit(e: React.FormEvent) {
    e.preventDefault();
    try {
      await apiClient("/auth/register", { method: "POST", body: JSON.stringify({ name, email, password }) });
      setMsg("Cadastro realizado. Faça login.");
    } catch (err: any) { setMsg(err.message); }
  }

  return <form onSubmit={submit} className="space-y-3 max-w-md bg-white p-4 rounded"><h1 className="text-xl">Cadastro</h1><input placeholder="Nome" value={name} onChange={e=>setName(e.target.value)} /><input placeholder="Email" value={email} onChange={e=>setEmail(e.target.value)} /><input type="password" placeholder="Senha" value={password} onChange={e=>setPassword(e.target.value)} /><button>Cadastrar</button><p>{msg}</p></form>;
}
