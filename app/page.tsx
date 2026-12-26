"use client";

import { useState } from "react";

const carta = ["Hamburguesa", "Patatas", "Ensalada", "Agua", "Refresco"];

export default function Sala() {
  const [mesa, setMesa] = useState(1);
  const [platos, setPlatos] = useState<string[]>([]);
  const [enviados, setEnviados] = useState<string[]>([]);

  function enviar() {
    setEnviados([...enviados, `Mesa ${mesa}: ${platos.join(", ")}`]);
    setPlatos([]);
  }

  return (
    <main className="mx-auto w-full max-w-md p-6">
      <h1 className="text-2xl font-bold">Comandas · Sala</h1>

      <label className="mt-4 block">
        Mesa{" "}
        <select
          className="border p-1"
          value={mesa}
          onChange={(e) => setMesa(Number(e.target.value))}
        >
          {[1, 2, 3, 4, 5].map((n) => (
            <option key={n} value={n}>{n}</option>
          ))}
        </select>
      </label>

      <div className="mt-4 flex flex-wrap gap-2">
        {carta.map((plato) => (
          <button
            key={plato}
            className="rounded border px-3 py-2"
            onClick={() => setPlatos([...platos, plato])}
          >
            {plato}
          </button>
        ))}
      </div>

      <p className="mt-4">Pedido: {platos.join(", ") || "vacío"}</p>

      <button
        className="mt-2 rounded border px-4 py-2 font-bold disabled:opacity-40"
        disabled={platos.length === 0}
        onClick={enviar}
      >
        Enviar a cocina
      </button>

      <h2 className="mt-6 font-bold">Enviados</h2>
      <ul>
        {enviados.map((pedido, i) => (
          <li key={i}>{pedido}</li>
        ))}
      </ul>
    </main>
  );
}