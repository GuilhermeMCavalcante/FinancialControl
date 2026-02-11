import "./globals.css";
import Link from "next/link";

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="pt-BR">
      <body>
        <nav className="bg-white border-b p-4 flex gap-4 text-sm">
          <Link href="/dashboard">Dashboard</Link>
          <Link href="/lancamentos">Lançamentos</Link>
          <Link href="/cartao">Cartão</Link>
          <Link href="/fixas">Fixas</Link>
          <Link href="/categorias">Categorias</Link>
          <Link href="/orcamentos">Orçamentos</Link>
        </nav>
        <main className="max-w-5xl mx-auto p-4">{children}</main>
      </body>
    </html>
  );
}
