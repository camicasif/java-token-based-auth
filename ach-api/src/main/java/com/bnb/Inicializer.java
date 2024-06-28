package com.bnb;

import com.bnb.bl.Banco;
import com.bnb.bl.Cuenta;
import com.bnb.bl.Transaccion;
import com.bnb.repository.CuentaRepository;
import com.bnb.repository.UserRepository;
import com.bnb.repository.bl.BancoRepository;
import com.bnb.repository.bl.TransaccionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class Inicializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final CuentaRepository cuentaRepository;
    private final BancoRepository bancoRepository;

    private final PasswordEncoder passwordEncoder;

    private final TransaccionRepository transaccionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (this.userRepository.findAll().isEmpty()) {
            UserEntity userEntity = new UserEntity();
            userEntity.setName("Cami");
            userEntity.setEstado(UserStatus.ACTIVO);
            userEntity.setPassword(this.passwordEncoder.encode("123"));
            userEntity.setEmail("camila@gmail.com");
            userEntity.setFirstName("Vargas");
            userEntity.setSecondName("Flores");
            userEntity.setAddress("Pasillo Tarija #77");
            userEntity.setPhone("67709167");
            this.userRepository.save(userEntity);


            Cuenta cuenta = new Cuenta();
            Banco bancoBNB = new Banco();
            bancoBNB.setCodigo("1007");
            bancoBNB.setAbreviatura("BNB");
            bancoBNB.setNombre("Banco Nacional de Bolivia");
            this.bancoRepository.save(bancoBNB);
            cuenta.setId("12345");
            cuenta.setBanco(bancoBNB);
            cuenta.setMonto(new BigDecimal(10000));
            cuenta.setUser(userEntity);
            cuenta.setMoneda(Transaccion.Moneda.BOLIVIANOS);
            cuenta.setEstadoCuenta(Cuenta.EstadoCuenta.ACTIVA);
            this.cuentaRepository.save(cuenta);

            List<String> nombresBancos = Arrays.asList(
                    "Bank of America", "JPMorgan Chase", "Citigroup", "Wells Fargo",
                    "Goldman Sachs", "Morgan Stanley", "HSBC", "Barclays",
                    "Deutsche Bank", "BNP Paribas", "Credit Suisse", "UBS",
                    "Santander", "BBVA", "ING Group", "Rabobank",
                    "UniCredit", "Lloyds Banking Group", "Royal Bank of Canada", "Scotiabank"
            );
            int codigo = 1000;
            for (String nombre : nombresBancos) {
                if (codigo==1007) codigo++;
                Banco banco = Banco.builder()
                        .codigo(Integer.toString(codigo))
                        .abreviatura(nombre)
                        .nombre("Descripción del " + nombre)
                        .build();
                this.bancoRepository.save(banco);
                codigo++;
            }

//
//                int batchSize = 1000;
//                int totalTransacciones = 500000;

//                for (int i = 0; i < totalTransacciones / batchSize; i++) {
//                    List<Transaccion> transacciones = IntStream.range(0, batchSize)
//                            .mapToObj(j -> crearTransaccionAleatoria(bancos, random))
//                            .collect(Collectors.toList());
//                    this.transaccionRepository.saveAll(transacciones);
//                    log.info("Batch " + (i + 1) + " de transacciones insertado");
//                }

            List<Banco> bancos = this.bancoRepository.findAll().stream()
                    .filter(banco -> !banco.getCodigo().equals("1007"))
                    .collect(Collectors.toList());
            Random random = new Random();
            int totalTransacciones = 100;

            for (int i = 0; i < totalTransacciones; i++) {
                Transaccion transaccion = crearTransaccionAleatoria(cuenta, bancos, random);
                this.transaccionRepository.save(transaccion);
                log.info("Transacción " + (i + 1) + " insertada");
            }

        }
    }

    private Transaccion crearTransaccionAleatoria(Cuenta cuentaOrigen, List<Banco> bancos, Random random) {
        Transaccion.Moneda moneda = Transaccion.Moneda.values()[random.nextInt(Transaccion.Moneda.values().length)];
        Transaccion.EstadoTransaccion estadoTransaccion = Transaccion.EstadoTransaccion.values()[random.nextInt(Transaccion.EstadoTransaccion.values().length)];
        double randomDouble = random.nextDouble() * 10000;
        BigDecimal importe = BigDecimal.valueOf(randomDouble);
        String glosa = "Transaccion " + UUID.randomUUID();
        String idCuentaDestino = UUID.randomUUID().toString();
        String nombreDestino = "Nombre Destino " + random.nextInt(1000);

        Banco bancoDestino = bancos.get(random.nextInt(bancos.size()));

        return Transaccion.builder()
                .idEfOrigen(cuentaOrigen.getBanco())
                .idEfDestino(bancoDestino)
                .idCuentaBNB(cuentaOrigen)
                .moneda(moneda)
                .estadoTransaccion(estadoTransaccion)
                .importe(importe)
                .glosa(glosa)
                .idCuentaExterior(idCuentaDestino)
                .nombreDestino(nombreDestino)
                .build();
    }
}
