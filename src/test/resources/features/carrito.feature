# language: es
@mobile @carrito @saucelabs
Característica: Carrito de compras - SauceLabs Mobile App
  Como usuario de la aplicación móvil de SauceLabs
  Quiero agregar productos al carrito de compras
  Para poder gestionar mis compras correctamente

  Antecedentes:
    Dado que estoy en la aplicación de SauceLabs


  @galeria @smoke
  Esquema del escenario: Validar que los productos cargan correctamente en la galería y se agregan al carrito
    Dado que estoy en la aplicación de SauceLabs
    Y valido que carguen correctamente los productos en la galería
    Cuando agrego <UNIDADES> unidad(es) del producto "<PRODUCTO>" al carrito
    Entonces valido que el carrito de compra se actualice correctamente con <UNIDADES> unidad(es) de "<PRODUCTO>"
    Y el contador del carrito refleja <UNIDADES> unidad(es)
    Y abro el carrito de compras para verificar los productos agregados

    Ejemplos:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt T-Shirt   | 1        |
      | Sauce Labs Bike Light     | 2        |
