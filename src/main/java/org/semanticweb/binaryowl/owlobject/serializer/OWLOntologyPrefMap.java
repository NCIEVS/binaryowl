/*
 * This file is part of the OWL API.
 *
 * The contents of this file are subject to the LGPL License, Version 3.0.
 *
 * Copyright (C) 2011, The University of Manchester
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see http://www.gnu.org/licenses/.
 *
 *
 * Alternatively, the contents of this file may be used under the terms of the Apache License, Version 2.0
 * in which case, the provisions of the Apache License Version 2.0 are applicable instead of those above.
 *
 * Copyright 2011, The University of Manchester
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.semanticweb.binaryowl.owlobject.serializer;

import java.io.IOException;
import java.util.Map;

import org.semanticweb.binaryowl.BinaryOWLParseException;
import org.semanticweb.binaryowl.stream.BinaryOWLInputStream;
import org.semanticweb.binaryowl.stream.BinaryOWLOutputStream;
import org.semanticweb.owlapi.formats.PrefixDocumentFormat;
import org.semanticweb.owlapi.formats.PrefixDocumentFormatImpl;
import org.semanticweb.owlapi.model.IRI;
import org.semanticweb.owlapi.model.OWLDocumentFormat;
import org.semanticweb.owlapi.model.PrefixManager;
import org.semanticweb.owlapi.util.DefaultPrefixManager;

/**
 * Author: Matthew Horridge<br>
 * Stanford University<br>
 * Bio-Medical Informatics Research Group<br>
 * Date: 25/04/2012
 */
public class OWLOntologyPrefMap {
	
	OWLDocumentFormat doc_format;
	
	public OWLDocumentFormat getFormat() {
		return doc_format;
	}

    public OWLOntologyPrefMap(OWLDocumentFormat format) {
		doc_format = format;
	}
    
    public OWLOntologyPrefMap(BinaryOWLInputStream inputStream) throws IOException, BinaryOWLParseException {
    	read(inputStream);
    }

	
    public void write(BinaryOWLOutputStream os) throws IOException {
    	if (doc_format.isPrefixOWLDocumentFormat()) {
    		PrefixDocumentFormat df = doc_format.asPrefixOWLDocumentFormat();
    		Map<String, String> pmap = df.getPrefixName2PrefixMap();
    		
    		os.writeInt(pmap.size());
    		for(String k : pmap.keySet()) {
    			//int ks = k.length();
    			String v = pmap.get(k);
    			IRI iri = IRI.create(v);
    			//OWLLiteral lit = new OWLLiteralImplString(k);
    			//os.writeOWLObject(lit);
    			//os.writeInt(ks);
    			os.writeUTF(k);
    			os.writeIRI(iri);
    		}
    	}        
    }

   
    private void read(BinaryOWLInputStream is) throws IOException, BinaryOWLParseException {
    	int size = is.readInt();
    	PrefixManager pm = new DefaultPrefixManager();
    	
    	for(int i = 0; i < size; i++) {
    		
    		//int ks = is.readInt();
    		
    		String k = is.readUTF();
    		
            //OWLLiteralSerializer litSer = new OWLLiteralSerializer();
    		//String k = litSer.read(is).getLiteral();
    		IRISerializer serializer = new IRISerializer();
    		IRI iri = serializer.readObject(is);
    		String v = iri.toString();
    		
    		pm.setPrefix(k, v);
    	}
    	
    	doc_format = new PrefixDocumentFormatImpl(pm);
    	
    	
    	
    }
}
