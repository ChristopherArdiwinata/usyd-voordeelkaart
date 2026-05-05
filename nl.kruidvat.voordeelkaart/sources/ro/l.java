package ro;

import com.fasterxml.jackson.databind.JsonMappingException;
import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: JsonDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l<T> implements uo.r {

    /* JADX INFO: compiled from: JsonDeserializer.java */
    public static abstract class a extends l<Object> {
        private a() {
        }
    }

    @Override // uo.r
    public Object b(g gVar) throws JsonMappingException {
        return d(gVar);
    }

    @Override // uo.r
    public T d(g gVar) throws JsonMappingException {
        return m();
    }

    public abstract T e(com.fasterxml.jackson.core.g gVar, g gVar2) throws IOException;

    public T f(com.fasterxml.jackson.core.g gVar, g gVar2, T t11) throws IOException {
        gVar2.a0(this);
        return e(gVar, gVar2);
    }

    public Object g(com.fasterxml.jackson.core.g gVar, g gVar2, bp.e eVar) throws IOException {
        return eVar.c(gVar, gVar2);
    }

    public Object h(com.fasterxml.jackson.core.g gVar, g gVar2, bp.e eVar, T t11) throws IOException {
        gVar2.a0(this);
        return g(gVar, gVar2, eVar);
    }

    public uo.u i(String str) {
        throw new IllegalArgumentException("Cannot handle managed/back reference '" + str + "': type: value deserializer of type " + getClass().getName() + " does not support them");
    }

    public ip.a j() {
        return ip.a.DYNAMIC;
    }

    public Object k(g gVar) throws JsonMappingException {
        return d(gVar);
    }

    public Collection<Object> l() {
        return null;
    }

    @Deprecated
    public T m() {
        return null;
    }

    public vo.s n() {
        return null;
    }

    public Class<?> o() {
        return null;
    }

    public boolean p() {
        return false;
    }

    public hp.g q() {
        return null;
    }

    public Boolean r(f fVar) {
        return null;
    }

    public l<T> s(ip.s sVar) {
        return this;
    }
}
