# 📝 Patrón de Diseño Strategy en Java

## 🔹 Descripción

El **patrón Strategy** es un **patrón de comportamiento** que permite **definir una familia de algoritmos**, encapsularlos y hacerlos intercambiables.  
Su objetivo principal es **cambiar el comportamiento de un objeto en tiempo de ejecución** sin necesidad de usar múltiples `if` o `switch`.

---

## 🔹 Componentes del Patrón

1. **Contexto (Context)**  
   - La clase que **utiliza un algoritmo**.  
   - No conoce los detalles internos de la implementación.  
   - Ejemplo: `ShoppingCart`, `Sorter`, `Notifier`.

2. **Estrategia (Strategy)**  
   - Interfaz común que define un método que todas las estrategias concretas implementan.  
   - Ejemplo: `PaymentStrategy` con método `pay(double amount)`.

3. **Estrategias concretas (Concrete Strategy)**  
   - Implementaciones específicas de la estrategia.  
   - Ejemplo: `CreditCardPayment`, `PayPalPayment`, `CryptoPayment`.

---

## 🔹 Diagrama Conceptual

