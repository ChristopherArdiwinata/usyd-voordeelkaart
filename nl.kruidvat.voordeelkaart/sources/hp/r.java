package hp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: TypeParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class r implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final p f35628a;

    /* JADX INFO: compiled from: TypeParser.java */
    static final class a extends StringTokenizer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f35629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f35630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected String f35631c;

        public a(String str) {
            super(str, "<,>", true);
            this.f35629a = str;
        }

        public String a() {
            return this.f35629a;
        }

        public String b() {
            return this.f35629a.substring(this.f35630b);
        }

        public void c(String str) {
            this.f35631c = str;
        }

        @Override // java.util.StringTokenizer
        public boolean hasMoreTokens() {
            return this.f35631c != null || super.hasMoreTokens();
        }

        @Override // java.util.StringTokenizer
        public String nextToken() {
            String str = this.f35631c;
            if (str != null) {
                this.f35631c = null;
                return str;
            }
            String strNextToken = super.nextToken();
            this.f35630b += strNextToken.length();
            return strNextToken.trim();
        }
    }

    public r(p pVar) {
        this.f35628a = pVar;
    }

    protected IllegalArgumentException a(a aVar, String str) {
        return new IllegalArgumentException(String.format("Failed to parse type '%s' (remaining: '%s'): %s", aVar.a(), aVar.b(), str));
    }

    protected Class<?> b(String str, a aVar) {
        try {
            return this.f35628a.K(str);
        } catch (Exception e11) {
            ip.h.k0(e11);
            throw a(aVar, "Cannot locate class '" + str + "', problem: " + e11.getMessage());
        }
    }

    public ro.k c(String str) throws IllegalArgumentException {
        a aVar = new a(str.trim());
        ro.k kVarD = d(aVar);
        if (aVar.hasMoreTokens()) {
            throw a(aVar, "Unexpected tokens after complete type");
        }
        return kVarD;
    }

    protected ro.k d(a aVar) throws IllegalArgumentException {
        if (!aVar.hasMoreTokens()) {
            throw a(aVar, "Unexpected end-of-string");
        }
        Class<?> clsB = b(aVar.nextToken(), aVar);
        if (aVar.hasMoreTokens()) {
            String strNextToken = aVar.nextToken();
            if ("<".equals(strNextToken)) {
                return this.f35628a.i(null, clsB, o.b(clsB, e(aVar)));
            }
            aVar.c(strNextToken);
        }
        return this.f35628a.i(null, clsB, o.i());
    }

    protected List<ro.k> e(a aVar) throws IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        while (aVar.hasMoreTokens()) {
            arrayList.add(d(aVar));
            if (!aVar.hasMoreTokens()) {
                break;
            }
            String strNextToken = aVar.nextToken();
            if (">".equals(strNextToken)) {
                return arrayList;
            }
            if (!",".equals(strNextToken)) {
                throw a(aVar, "Unexpected token '" + strNextToken + "', expected ',' or '>')");
            }
        }
        throw a(aVar, "Unexpected end-of-string");
    }
}
