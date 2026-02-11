"use client";
import { useState } from "react";
import { apiClient } from "../../lib/apiClient";

export default function LoginPage() {
  const [email, setEmail] = useState("user@local.dev");
  const [password, setPassword] = useState("123456");
  const [msg, setMsg] = useState("");

  async function submit(e: React.FormEvent) {
    e.preventDefault();
    try {
      const res = await apiClient("/auth/login", { method: "POST", body: JSON.stringify({ email, password }) });
      localStorage.setItem("token", res.token);
      window.location.href = "/dashboard";
    } catch (err: any) { setMsg(err.message); }
  }

  return <form onSubmit={submit} className="space-y-3 max-w-md bg-white p-4 rounded"><h1 className="text-xl">Login</h1><input value={email} onChange={e=>setEmail(e.target.value)} /><input type="password" value={password} onChange={e=>setPassword(e.target.value)} /><button>Entrar</button><p>{msg}</p></form>;
}
