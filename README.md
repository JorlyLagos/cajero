# cajero

Simulador de Cajero Automático - JSF
Este aplicativo simula las operaciones esenciales de un cajero automático utilizando JavaServer Faces (JSF) y Jakarta EE. La aplicación permite gestionar transacciones financieras básicas validando la identidad del usuario mediante un PIN y consultando datos desde una fuente externa.

Funcionalidades
Gestión de Clientes: Carga automática de 5 clientes de prueba desde un archivo usuarios.txt.

Depósitos: Permite aumentar el saldo tras validar el PIN y el monto ingresado.

Retiros: Permite extraer fondos verificando disponibilidad de saldo, validez del PIN y montos positivos.

Consulta de Saldo: Visualización en tiempo real del estado actual de la cuenta.

Validaciones: Mensajes claros en pantalla para casos de PIN inválido, saldo insuficiente o montos incorrectos.
