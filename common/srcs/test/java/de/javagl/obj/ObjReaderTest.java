package de.javagl.obj;

import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.io.StringReader;

import org.junit.Test;

public class ObjReaderTest
{
    @Test
    public void testLineContinuation() throws IOException
    {
        String objString =
            "v 0.0 1.0\\\n" +
            " 2.0\n" +
            "v 3.0 4.0 5.0\n";
        Obj obj = ObjReader.read(new StringReader(objString));
        assertEquals(2, obj.getNumVertices());
        assertEquals(FloatTuples.create(0.0f, 1.0f, 2.0f), obj.getVertex(0));
        assertEquals(FloatTuples.create(3.0f, 4.0f, 5.0f), obj.getVertex(1));
    }
}
