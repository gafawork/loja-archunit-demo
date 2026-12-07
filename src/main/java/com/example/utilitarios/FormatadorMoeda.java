package com.example.utilitarios;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

// ✘ VIOLAÇÃO AllTypesInApplicationPackage: fora de com.example.loja,
//   então o component scan da LojaApplication nunca registra este bean.
@Component
public class FormatadorMoeda {

    public String formatar(BigDecimal valor) {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(valor);
    }
}
