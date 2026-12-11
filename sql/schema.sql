-- PostgreSQL. Primero crea la base "unicomida_db" y ejecuta este script dentro de ella.
CREATE TABLE usuario (
    id_usuario INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre     VARCHAR(80)  NOT NULL,
    correo     VARCHAR(100) NOT NULL UNIQUE,
    rol        VARCHAR(20)  NOT NULL CHECK (rol IN ('ESTUDIANTE','DOCENTE','CAJERO','ADMIN'))
);

CREATE TABLE producto (
    id_producto INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre      VARCHAR(80)  NOT NULL UNIQUE,
    precio      NUMERIC(8,2) NOT NULL CHECK (precio > 0),
    stock       INT          NOT NULL DEFAULT 0 CHECK (stock >= 0)
);

CREATE TABLE pedido (
    id_pedido  INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_usuario INT           NOT NULL REFERENCES usuario(id_usuario),
    fecha      TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado     VARCHAR(20)   NOT NULL DEFAULT 'CREADO'
               CHECK (estado IN ('CREADO','PAGADO','EN_PREPARACION','LISTO','ENTREGADO')),
    total      NUMERIC(10,2) NOT NULL
);

CREATE TABLE detalle_pedido (
    id_detalle  INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_pedido   INT           NOT NULL REFERENCES pedido(id_pedido),
    id_producto INT           NOT NULL REFERENCES producto(id_producto),
    cantidad    INT           NOT NULL CHECK (cantidad > 0),
    subtotal    NUMERIC(10,2) NOT NULL
);

CREATE TABLE pago (
    id_pago   INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_pedido INT           NOT NULL REFERENCES pedido(id_pedido),
    metodo    VARCHAR(20)   NOT NULL CHECK (metodo IN ('EFECTIVO','TARJETA','YAPE','PLIN')),
    monto     NUMERIC(10,2) NOT NULL,
    fecha     TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP
);
