namespace SistemaRecibo.Entidades;

// Recibo de saída imutável.
// O "positional record" gera automaticamente propriedades somente leitura (init),
// construtor, ToString(), Equals() e GetHashCode() comparando por valor.
// Depois de criado, ninguém consegue alterar a placa ou o valor do recibo.
public record ReciboSaida(string Placa, decimal ValorFinalPago);
