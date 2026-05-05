package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;
import io.o;
import ip.h;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class JsonMappingException extends DatabindException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected LinkedList<a> f14836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient Closeable f14837c;

    public JsonMappingException(Closeable closeable, String str) {
        super(str);
        this.f14837c = closeable;
        if (closeable instanceof g) {
            this.f14781a = ((g) closeable).V1();
        }
    }

    private static g h(ro.g gVar) {
        if (gVar == null) {
            return null;
        }
        return gVar.Y();
    }

    public static JsonMappingException i(e eVar, String str) {
        return new JsonMappingException(eVar, str, (Throwable) null);
    }

    public static JsonMappingException j(e eVar, String str, Throwable th2) {
        return new JsonMappingException(eVar, str, th2);
    }

    public static JsonMappingException k(g gVar, String str) {
        return new JsonMappingException(gVar, str);
    }

    public static JsonMappingException l(g gVar, String str, Throwable th2) {
        return new JsonMappingException(gVar, str, th2);
    }

    public static JsonMappingException m(ro.g gVar, String str) {
        return new JsonMappingException(h(gVar), str);
    }

    public static JsonMappingException n(IOException iOException) {
        return new JsonMappingException(null, String.format("Unexpected IOException (of type %s): %s", iOException.getClass().getName(), h.o(iOException)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.fasterxml.jackson.databind.JsonMappingException r(java.lang.Throwable r3, com.fasterxml.jackson.databind.JsonMappingException.a r4) {
        /*
            boolean r0 = r3 instanceof com.fasterxml.jackson.databind.JsonMappingException
            if (r0 == 0) goto L7
            com.fasterxml.jackson.databind.JsonMappingException r3 = (com.fasterxml.jackson.databind.JsonMappingException) r3
            goto L4a
        L7:
            java.lang.String r0 = ip.h.o(r3)
            if (r0 == 0) goto L13
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L31
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "(was "
            r0.append(r1)
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L31:
            boolean r1 = r3 instanceof com.fasterxml.jackson.core.JacksonException
            if (r1 == 0) goto L43
            r1 = r3
            com.fasterxml.jackson.core.JacksonException r1 = (com.fasterxml.jackson.core.JacksonException) r1
            java.lang.Object r1 = r1.c()
            boolean r2 = r1 instanceof java.io.Closeable
            if (r2 == 0) goto L43
            java.io.Closeable r1 = (java.io.Closeable) r1
            goto L44
        L43:
            r1 = 0
        L44:
            com.fasterxml.jackson.databind.JsonMappingException r2 = new com.fasterxml.jackson.databind.JsonMappingException
            r2.<init>(r1, r0, r3)
            r3 = r2
        L4a:
            r3.p(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.JsonMappingException.r(java.lang.Throwable, com.fasterxml.jackson.databind.JsonMappingException$a):com.fasterxml.jackson.databind.JsonMappingException");
    }

    public static JsonMappingException s(Throwable th2, Object obj, int i11) {
        return r(th2, new a(obj, i11));
    }

    public static JsonMappingException t(Throwable th2, Object obj, String str) {
        return r(th2, new a(obj, str));
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, com.fasterxml.jackson.core.JacksonException
    @o
    public Object c() {
        return this.f14837c;
    }

    @Override // com.fasterxml.jackson.databind.DatabindException
    public void e(Object obj, String str) {
        p(new a(obj, str));
    }

    protected void f(StringBuilder sb2) {
        LinkedList<a> linkedList = this.f14836b;
        if (linkedList == null) {
            return;
        }
        Iterator<a> it = linkedList.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().toString());
            if (it.hasNext()) {
                sb2.append("->");
            }
        }
    }

    protected String g() {
        String message = super.getMessage();
        if (this.f14836b == null) {
            return message;
        }
        StringBuilder sb2 = message == null ? new StringBuilder() : new StringBuilder(message);
        sb2.append(" (through reference chain: ");
        StringBuilder sbO = o(sb2);
        sbO.append(')');
        return sbO.toString();
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return g();
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String getMessage() {
        return g();
    }

    public StringBuilder o(StringBuilder sb2) {
        f(sb2);
        return sb2;
    }

    public void p(a aVar) {
        if (this.f14836b == null) {
            this.f14836b = new LinkedList<>();
        }
        if (this.f14836b.size() < 1000) {
            this.f14836b.addFirst(aVar);
        }
    }

    public JsonMappingException q(Throwable th2) {
        initCause(th2);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonProcessingException, java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected transient Object f14838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected String f14839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f14840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected String f14841d;

        protected a() {
            this.f14840c = -1;
        }

        public String a() {
            if (this.f14841d == null) {
                StringBuilder sb2 = new StringBuilder();
                Object obj = this.f14838a;
                if (obj != null) {
                    Class<?> componentType = obj instanceof Class ? (Class) obj : obj.getClass();
                    int i11 = 0;
                    while (componentType.isArray()) {
                        componentType = componentType.getComponentType();
                        i11++;
                    }
                    sb2.append(componentType.getName());
                    while (true) {
                        i11--;
                        if (i11 < 0) {
                            break;
                        }
                        sb2.append("[]");
                    }
                } else {
                    sb2.append("UNKNOWN");
                }
                sb2.append('[');
                if (this.f14839b != null) {
                    sb2.append('\"');
                    sb2.append(this.f14839b);
                    sb2.append('\"');
                } else {
                    int i12 = this.f14840c;
                    if (i12 >= 0) {
                        sb2.append(i12);
                    } else {
                        sb2.append('?');
                    }
                }
                sb2.append(']');
                this.f14841d = sb2.toString();
            }
            return this.f14841d;
        }

        public String toString() {
            return a();
        }

        public a(Object obj, String str) {
            this.f14840c = -1;
            this.f14838a = obj;
            if (str != null) {
                this.f14839b = str;
                return;
            }
            throw new NullPointerException("Cannot pass null fieldName");
        }

        public a(Object obj, int i11) {
            this.f14838a = obj;
            this.f14840c = i11;
        }
    }

    public JsonMappingException(Closeable closeable, String str, Throwable th2) {
        super(str, th2);
        this.f14837c = closeable;
        if (th2 instanceof JacksonException) {
            this.f14781a = ((JacksonException) th2).a();
        } else if (closeable instanceof g) {
            this.f14781a = ((g) closeable).V1();
        }
    }

    public JsonMappingException(Closeable closeable, String str, f fVar) {
        super(str, fVar);
        this.f14837c = closeable;
    }
}
