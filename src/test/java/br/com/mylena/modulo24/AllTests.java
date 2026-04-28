package br.com.mylena.modulo24;

import br.com.mylena.modulo24.service.ClienteServiceTest;
import br.com.mylena.modulo24.service.ContratoServiceTest;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({ClienteServiceTest.class, ContratoServiceTest.class})
public class AllTests {
}
