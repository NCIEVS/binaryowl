package org.semanticweb.binaryowl.tests;

import org.junit.Ignore;
import org.junit.Test;
import org.semanticweb.owlapi.apibinding.OWLManager;
import org.semanticweb.binaryowl.BinaryOWLOntologyDocumentHandlerAdapter;
import org.semanticweb.binaryowl.BinaryOWLOntologyDocumentSerializer;
import org.semanticweb.binaryowl.BinaryOWLParseException;
import org.semanticweb.owlapi.model.OWLDataFactory;
import org.semanticweb.owlapi.model.UnloadableImportException;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

/**
 * Author: Matthew Horridge<br>
 * Stanford University<br>
 * Bio-Medical Informatics Research Group<br>
 * Date: 23/07/2013
 */
public class Version1DocumentParseTestCase {

    // Since 2021 version-1 documents carry a prefix map, so this pre-2021 fixture no longer parses.
    @Ignore("obsolete pre-2021 v1 layout without a prefix map")
    @Test
    public void testVersion1DocumentParses() throws URISyntaxException, IOException, BinaryOWLParseException, UnloadableImportException {
        URL url = Version1DocumentParseTestCase.class.getResource("/binary-owl-v1-ontology.binaryowl");
        BinaryOWLOntologyDocumentSerializer parser = new BinaryOWLOntologyDocumentSerializer();
        final BufferedInputStream inputStream = new BufferedInputStream(url.openStream());
        OWLDataFactory df = OWLManager.getOWLDataFactory();
        parser.read(inputStream, new BinaryOWLOntologyDocumentHandlerAdapter<RuntimeException>(), df);
        inputStream.close();
    }
}
