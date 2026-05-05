package xo;

import com.fasterxml.jackson.databind.JsonMappingException;
import ep.r;
import ip.n;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import ro.l;
import ro.o;
import ro.y;
import uo.p;

/* JADX INFO: compiled from: OptionalHandlerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class k implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f87707c = Node.class;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class<?> f87708d = Document.class;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f87709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f87710f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f87711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Object> f87712b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    static {
        a aVarC = null;
        try {
            aVarC = a.c();
        } catch (Throwable th2) {
            n.b(th2);
        }
        f87709e = aVarC;
        f87710f = new k();
    }

    protected k() {
        HashMap map = new HashMap();
        this.f87711a = map;
        map.put("java.sql.Date", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$SqlDateDeserializer");
        map.put("java.sql.Timestamp", "com.fasterxml.jackson.databind.deser.std.DateDeserializers$TimestampDeserializer");
        HashMap map2 = new HashMap();
        this.f87712b = map2;
        map2.put("java.sql.Timestamp", gp.k.f32860f);
        map2.put("java.sql.Date", "com.fasterxml.jackson.databind.ser.std.SqlDateSerializer");
        map2.put("java.sql.Time", "com.fasterxml.jackson.databind.ser.std.SqlTimeSerializer");
        map2.put("java.sql.Blob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
        map2.put("javax.sql.rowset.serial.SerialBlob", "com.fasterxml.jackson.databind.ext.SqlBlobSerializer");
    }

    private boolean a(Class<?> cls, Class<?> cls2) {
        return cls2 != null && cls2.isAssignableFrom(cls);
    }

    private boolean d(Class<?> cls, String str) {
        do {
            cls = cls.getSuperclass();
            if (cls == null || cls == Object.class) {
                return false;
            }
        } while (!cls.getName().startsWith(str));
        return true;
    }

    private Object e(Class<?> cls, ro.k kVar) {
        try {
            return ip.h.l(cls, false);
        } catch (Throwable th2) {
            n.b(th2);
            throw new IllegalStateException("Failed to create instance of `" + cls.getName() + "` for handling values of type " + ip.h.G(kVar) + ", problem: (" + th2.getClass().getName() + ") " + th2.getMessage());
        }
    }

    private Object f(String str, ro.k kVar) {
        try {
            return e(Class.forName(str), kVar);
        } catch (Throwable th2) {
            n.b(th2);
            throw new IllegalStateException("Failed to find class `" + str + "` for handling values of type " + ip.h.G(kVar) + ", problem: (" + th2.getClass().getName() + ") " + th2.getMessage());
        }
    }

    public l<?> b(ro.k kVar, ro.f fVar, ro.c cVar) throws JsonMappingException {
        Object objF;
        l<?> lVarA;
        Class<?> clsQ = kVar.q();
        a aVar = f87709e;
        if (aVar != null && (lVarA = aVar.a(clsQ)) != null) {
            return lVarA;
        }
        if (a(clsQ, f87707c)) {
            return (l) f("com.fasterxml.jackson.databind.ext.DOMDeserializer$NodeDeserializer", kVar);
        }
        if (a(clsQ, f87708d)) {
            return (l) f("com.fasterxml.jackson.databind.ext.DOMDeserializer$DocumentDeserializer", kVar);
        }
        String name = clsQ.getName();
        String str = this.f87711a.get(name);
        if (str != null) {
            return (l) f(str, kVar);
        }
        if ((name.startsWith("javax.xml.") || d(clsQ, "javax.xml.")) && (objF = f("com.fasterxml.jackson.databind.ext.CoreXMLDeserializers", kVar)) != null) {
            return ((p) objF).c(kVar, fVar, cVar);
        }
        return null;
    }

    public o<?> c(y yVar, ro.k kVar, ro.c cVar) {
        Object objF;
        o<?> oVarB;
        Class<?> clsQ = kVar.q();
        if (a(clsQ, f87707c)) {
            return (o) f("com.fasterxml.jackson.databind.ext.DOMSerializer", kVar);
        }
        a aVar = f87709e;
        if (aVar != null && (oVarB = aVar.b(clsQ)) != null) {
            return oVarB;
        }
        String name = clsQ.getName();
        Object obj = this.f87712b.get(name);
        if (obj != null) {
            return obj instanceof o ? (o) obj : (o) f((String) obj, kVar);
        }
        if ((name.startsWith("javax.xml.") || d(clsQ, "javax.xml.")) && (objF = f("com.fasterxml.jackson.databind.ext.CoreXMLSerializers", kVar)) != null) {
            return ((r) objF).g(yVar, kVar, cVar);
        }
        return null;
    }
}
