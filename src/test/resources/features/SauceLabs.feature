# language: es
Característica: Login en SauceLabs

  @login
  Escenario: Inicio de sesión exitoso
    Dado que me encuentro en la aplicación de SauceLabs
    Cuando ingresa mi usuario "<USUARIO>" y contraseña "<PASSWORD>"
    Y hago clic en el botón Login
    Entonces valido que carguen correctamente los productos en la galería

    Ejemplos:
      | USUARIO           | PASSWORD     |
      | dany condor solano| solano088    |