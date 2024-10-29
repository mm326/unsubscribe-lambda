package serveless.unsubscribe.lambda.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UriParserTest {


    private UriParser underTest;

    @BeforeEach
    public void setUp() {
        underTest = new UriParser();
    }

    @Test
    public void testExtractUrlWithAngleBrackets() {
        String input = "<https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd>, <mailto:unsubscribe@jz.d.sender-sib.com?subject=unsub-xtmncgvjikmbj&body=xtmncgvjikmbj>";
        String expected = "https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd";
        String actual = underTest.parseUri(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUrlWithHttp() {
        String input = "<http://example.com/resource?param=value>";
        String expected = "http://example.com/resource?param=value";
        String actual = underTest.parseUri(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUrlWithoutAngleBrackets() {
        String input = "https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd";
        String expected = "https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd";
        String actual = underTest.parseUri(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExtractUrlFromPlainText() {
        String input = "Here is the link: https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd";
        String expected = "https://click.digital.petsathome.com/subscription_center.aspx?jwt=sv.wfs.dd";
        String actual = underTest.parseUri(input);
        assertEquals(expected, actual);
    }
}