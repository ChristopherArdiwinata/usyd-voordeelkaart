package wo;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FromStringDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p<T> extends g0<T> {

    /* JADX INFO: compiled from: FromStringDeserializer.java */
    public static class a extends p<Object> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final int f84479e;

        protected a(Class<?> cls, int i11) {
            super(cls);
            this.f84479e = i11;
        }

        private Locale b1(String str, int i11, String str2, String str3, int i12) {
            String strSubstring = "";
            if (i12 > 0 && i12 > i11) {
                try {
                    strSubstring = str.substring(i11 + 1, i12);
                } catch (IllformedLocaleException unused) {
                    return new Locale(str2, str3, "");
                }
            }
            String strSubstring2 = str.substring(i12 + 2);
            int iIndexOf = strSubstring2.indexOf(95);
            if (iIndexOf < 0) {
                int iIndexOf2 = strSubstring2.indexOf(45);
                return iIndexOf2 < 0 ? new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2).build() : new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setExtension(strSubstring2.charAt(0), strSubstring2.substring(iIndexOf2 + 1)).build();
            }
            int length = strSubstring2.length();
            Locale.Builder script = new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2.substring(0, iIndexOf));
            int i13 = iIndexOf + 1;
            if (i13 < length) {
                script = script.setExtension(strSubstring2.charAt(i13), strSubstring2.substring(Math.min(length, iIndexOf + 3)));
            }
            return script.build();
        }

        private Locale c1(String str, ro.g gVar) throws IOException {
            int iD1 = d1(str);
            if (iD1 < 0) {
                return new Locale(str);
            }
            String strSubstring = str.substring(0, iD1);
            String strSubstring2 = str.substring(iD1 + 1);
            int iD12 = d1(strSubstring2);
            if (iD12 < 0) {
                return new Locale(strSubstring, strSubstring2);
            }
            String strSubstring3 = strSubstring2.substring(0, iD12);
            int iIndexOf = strSubstring2.indexOf("_#");
            return iIndexOf < 0 ? new Locale(strSubstring, strSubstring3, strSubstring2.substring(iD12 + 1)) : b1(strSubstring2, iD12, strSubstring, strSubstring3, iIndexOf);
        }

        @Override // wo.p
        protected Object T0(String str, ro.g gVar) throws IOException {
            switch (this.f84479e) {
                case 1:
                    return new File(str);
                case 2:
                    return new URL(str);
                case 3:
                    return URI.create(str);
                case 4:
                    try {
                        return gVar.F(str);
                    } catch (Exception e11) {
                        return gVar.b0(this.f84370a, str, ip.h.F(e11));
                    }
                case 5:
                    return gVar.l().B(str);
                case 6:
                    return Currency.getInstance(str);
                case 7:
                    return Pattern.compile(str);
                case 8:
                    return c1(str, gVar);
                case 9:
                    return Charset.forName(str);
                case 10:
                    return DesugarTimeZone.getTimeZone(str);
                case 11:
                    return InetAddress.getByName(str);
                case 12:
                    if (str.startsWith("[")) {
                        int iLastIndexOf = str.lastIndexOf(93);
                        if (iLastIndexOf == -1) {
                            throw new InvalidFormatException(gVar.Y(), "Bracketed IPv6 address must contain closing bracket", str, InetSocketAddress.class);
                        }
                        int iIndexOf = str.indexOf(58, iLastIndexOf);
                        return new InetSocketAddress(str.substring(0, iLastIndexOf + 1), iIndexOf > -1 ? Integer.parseInt(str.substring(iIndexOf + 1)) : 0);
                    }
                    int iIndexOf2 = str.indexOf(58);
                    if (iIndexOf2 >= 0) {
                        int i11 = iIndexOf2 + 1;
                        if (str.indexOf(58, i11) < 0) {
                            return new InetSocketAddress(str.substring(0, iIndexOf2), Integer.parseInt(str.substring(i11)));
                        }
                    }
                    return new InetSocketAddress(str, 0);
                default:
                    qo.r.a();
                    return null;
            }
        }

        @Override // wo.p
        protected Object W0(ro.g gVar) throws IOException {
            return k(gVar);
        }

        @Override // wo.p
        protected boolean Y0() {
            return this.f84479e != 7;
        }

        protected int d1(String str) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = str.charAt(i11);
                if (cCharAt == '_' || cCharAt == '-') {
                    return i11;
                }
            }
            return -1;
        }

        @Override // ro.l
        public Object k(ro.g gVar) throws JsonMappingException {
            int i11 = this.f84479e;
            return i11 != 3 ? i11 != 8 ? super.k(gVar) : Locale.ROOT : URI.create("");
        }
    }

    /* JADX INFO: compiled from: FromStringDeserializer.java */
    static class b extends p<Object> {
        public b() {
            super(StringBuffer.class);
        }

        @Override // wo.p
        protected Object T0(String str, ro.g gVar) throws IOException {
            return new StringBuffer(str);
        }

        @Override // wo.p, ro.l
        public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strB2 = gVar.b2();
            return strB2 != null ? T0(strB2, gVar2) : super.e(gVar, gVar2);
        }

        @Override // ro.l
        public Object k(ro.g gVar) {
            return new StringBuffer();
        }

        @Override // wo.p, wo.g0, ro.l
        public hp.g q() {
            return hp.g.Textual;
        }
    }

    /* JADX INFO: compiled from: FromStringDeserializer.java */
    static class c extends p<Object> {
        public c() {
            super(StringBuilder.class);
        }

        @Override // wo.p
        protected Object T0(String str, ro.g gVar) throws IOException {
            return new StringBuilder(str);
        }

        @Override // wo.p, ro.l
        public Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
            String strB2 = gVar.b2();
            return strB2 != null ? T0(strB2, gVar2) : super.e(gVar, gVar2);
        }

        @Override // ro.l
        public Object k(ro.g gVar) throws JsonMappingException {
            return new StringBuilder();
        }

        @Override // wo.p, wo.g0, ro.l
        public hp.g q() {
            return hp.g.Textual;
        }
    }

    protected p(Class<?> cls) {
        super(cls);
    }

    public static p<?> Z0(Class<?> cls) {
        int i11;
        if (cls == File.class) {
            i11 = 1;
        } else if (cls == URL.class) {
            i11 = 2;
        } else if (cls == URI.class) {
            i11 = 3;
        } else if (cls == Class.class) {
            i11 = 4;
        } else if (cls == ro.k.class) {
            i11 = 5;
        } else if (cls == Currency.class) {
            i11 = 6;
        } else if (cls == Pattern.class) {
            i11 = 7;
        } else if (cls == Locale.class) {
            i11 = 8;
        } else if (cls == Charset.class) {
            i11 = 9;
        } else if (cls == TimeZone.class) {
            i11 = 10;
        } else if (cls == InetAddress.class) {
            i11 = 11;
        } else {
            if (cls != InetSocketAddress.class) {
                if (cls == StringBuilder.class) {
                    return new c();
                }
                if (cls == StringBuffer.class) {
                    return new b();
                }
                return null;
            }
            i11 = 12;
        }
        return new a(cls, i11);
    }

    public static Class<?>[] a1() {
        return new Class[]{File.class, URL.class, URI.class, Class.class, ro.k.class, Currency.class, Pattern.class, Locale.class, Charset.class, TimeZone.class, InetAddress.class, InetSocketAddress.class, StringBuilder.class, StringBuffer.class};
    }

    protected abstract T T0(String str, ro.g gVar) throws IOException;

    protected T U0(Object obj, ro.g gVar) throws IOException {
        gVar.I0(this, "Don't know how to convert embedded Object of type %s into %s", obj.getClass().getName(), this.f84370a.getName());
        return null;
    }

    protected Object V0(ro.g gVar) throws IOException {
        to.b bVarG = gVar.G(q(), this.f84370a, to.e.EmptyString);
        if (bVarG == to.b.Fail) {
            gVar.I0(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", J());
        }
        return bVarG == to.b.AsNull ? d(gVar) : bVarG == to.b.AsEmpty ? k(gVar) : W0(gVar);
    }

    protected Object W0(ro.g gVar) throws IOException {
        return d(gVar);
    }

    protected Object X0(com.fasterxml.jackson.core.g gVar, ro.g gVar2, com.fasterxml.jackson.core.i iVar) throws IOException {
        if (iVar == com.fasterxml.jackson.core.i.START_ARRAY) {
            return L(gVar, gVar2);
        }
        if (iVar != com.fasterxml.jackson.core.i.VALUE_EMBEDDED_OBJECT) {
            return gVar2.g0(this.f84370a, gVar);
        }
        Object objV0 = gVar.v0();
        if (objV0 == null) {
            return null;
        }
        return this.f84370a.isAssignableFrom(objV0.getClass()) ? objV0 : U0(objV0, gVar2);
    }

    protected boolean Y0() {
        return true;
    }

    @Override // ro.l
    public T e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException {
        String strB2 = gVar.b2();
        if (strB2 == null) {
            com.fasterxml.jackson.core.i iVarZ = gVar.z();
            if (iVarZ != com.fasterxml.jackson.core.i.START_OBJECT) {
                return (T) X0(gVar, gVar2, iVarZ);
            }
            strB2 = gVar2.E(gVar, this, this.f84370a);
        }
        if (strB2.isEmpty()) {
            return (T) V0(gVar2);
        }
        if (Y0()) {
            String strTrim = strB2.trim();
            if (strTrim != strB2 && strTrim.isEmpty()) {
                return (T) V0(gVar2);
            }
            strB2 = strTrim;
        }
        try {
            return T0(strB2, gVar2);
        } catch (IllegalArgumentException | MalformedURLException e11) {
            String message = e11.getMessage();
            String str = "not a valid textual representation";
            if (message != null) {
                str = "not a valid textual representation, problem: " + message;
            }
            throw gVar2.U0(strB2, this.f84370a, str).q(e11);
        }
    }

    @Override // wo.g0, ro.l
    public hp.g q() {
        return hp.g.OtherScalar;
    }
}
