# DS.2E1--Ejercicio-8-Refactorizaci-n-hacia-Inyecci-n-de-Dependencias

&gt; **Explicación y Razonamiento de la Solución (para documentar):** Para desacoplar los servicios cliente de llamadas estáticas rígidas y facilitar la realización de pruebas unitarias sin perder la instancia única del servicio, se refactorizó la pasarela de pago.

* **Abstracción mediante Interfaz (** **ServicioDePago** **):** Permite que los componentes cliente dependan de una interfaz abstracta y reciban el servicio por constructor (Inyección de Dependencias) o un mock en pruebas unitarias.
* **Control de Instancia Única:** La clase `PasarelaPago` conserva su patrón **Singleton** (constructor privado y `getInstancia()`), garantizando un único punto de cobro centralizado con registro sincronizado de operaciones.

* <img width="1280" height="226" alt="captura" src="https://github.com/user-attachments/assets/5105cdd5-a50c-4824-9f55-f7d78dac9215" />
