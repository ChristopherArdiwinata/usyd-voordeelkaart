package uo;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import vo.y;

/* JADX INFO: compiled from: ValueInstantiator.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w {
    public Object A(ro.g gVar, Object obj) throws IOException {
        return gVar.c0(H(), this, null, "no delegate creator specified", new Object[0]);
    }

    public yo.p B() {
        return null;
    }

    public ro.k C(ro.f fVar) {
        return null;
    }

    public yo.p D() {
        return null;
    }

    public yo.p E() {
        return null;
    }

    public ro.k F(ro.f fVar) {
        return null;
    }

    public u[] G(ro.f fVar) {
        return null;
    }

    public Class<?> H() {
        return Object.class;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return false;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return false;
    }

    public boolean j() {
        return D() != null;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return j() || k() || i() || g() || h() || e() || f() || d() || c();
    }

    public Object n(ro.g gVar, BigDecimal bigDecimal) throws IOException {
        return gVar.c0(H(), this, null, "no BigDecimal/double/Double-argument constructor/factory method to deserialize from Number value (%s)", bigDecimal);
    }

    public Object o(ro.g gVar, BigInteger bigInteger) throws IOException {
        return gVar.c0(H(), this, null, "no BigInteger-argument constructor/factory method to deserialize from Number value (%s)", bigInteger);
    }

    public Object p(ro.g gVar, boolean z11) throws IOException {
        return gVar.c0(H(), this, null, "no boolean/Boolean-argument constructor/factory method to deserialize from boolean value (%s)", Boolean.valueOf(z11));
    }

    public Object q(ro.g gVar, double d11) throws IOException {
        return gVar.c0(H(), this, null, "no double/Double-argument constructor/factory method to deserialize from Number value (%s)", Double.valueOf(d11));
    }

    public Object r(ro.g gVar, int i11) throws IOException {
        return gVar.c0(H(), this, null, "no int/Int-argument constructor/factory method to deserialize from Number value (%s)", Integer.valueOf(i11));
    }

    public Object s(ro.g gVar, long j11) throws IOException {
        return gVar.c0(H(), this, null, "no long/Long-argument constructor/factory method to deserialize from Number value (%s)", Long.valueOf(j11));
    }

    public Object t(ro.g gVar, Object[] objArr) throws IOException {
        return gVar.c0(H(), this, null, "no creator with arguments specified", new Object[0]);
    }

    public Object u(ro.g gVar, u[] uVarArr, y yVar) throws IOException {
        return t(gVar, yVar.g(uVarArr));
    }

    public Object v(ro.g gVar, String str) throws IOException {
        return gVar.c0(H(), this, gVar.Y(), "no String-argument constructor/factory method to deserialize from String value ('%s')", str);
    }

    public Object x(ro.g gVar, Object obj) throws IOException {
        return gVar.c0(H(), this, null, "no array delegate creator specified", new Object[0]);
    }

    public Object y(ro.g gVar) throws IOException {
        return gVar.c0(H(), this, null, "no default no-arguments constructor found", new Object[0]);
    }

    public Object z(ro.g gVar) throws IOException {
        return gVar.c0(H(), this, null, "neither default (no-arguments) nor with-arguments Creator found", new Object[0]);
    }

    /* JADX INFO: compiled from: ValueInstantiator.java */
    public static class a extends w implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Class<?> f76463a;

        public a(Class<?> cls) {
            this.f76463a = cls;
        }

        @Override // uo.w
        public Class<?> H() {
            return this.f76463a;
        }

        public a(ro.k kVar) {
            this.f76463a = kVar.q();
        }
    }

    public w m(ro.g gVar, ro.c cVar) throws JsonMappingException {
        return this;
    }
}
