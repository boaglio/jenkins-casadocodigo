package com.boaglio.minhasmoedas.teste;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.boaglio.minhasmoedas.repository.CotacaoRepository;

@SpringBootTest
public class CambioTest {

    @Autowired
    private CotacaoRepository cotacaoRepository;

	@Test
	public void testaCotacaoDolar() {

		long totalDeCotacoes =  cotacaoRepository.count();

		System.out.println(" totalDeCotacoes = "+totalDeCotacoes);

		assertTrue( totalDeCotacoes>200);

	}

}
