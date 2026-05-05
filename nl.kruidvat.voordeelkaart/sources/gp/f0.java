package gp;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: StdJdkSerializers.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 {

    /* JADX INFO: compiled from: StdJdkSerializers.java */
    public static class a extends i0<AtomicBoolean> {
        public a() {
            super(AtomicBoolean.class, false);
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void f(AtomicBoolean atomicBoolean, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.b1(atomicBoolean.get());
        }
    }

    /* JADX INFO: compiled from: StdJdkSerializers.java */
    public static class b extends i0<AtomicInteger> {
        public b() {
            super(AtomicInteger.class, false);
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void f(AtomicInteger atomicInteger, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Y1(atomicInteger.get());
        }
    }

    /* JADX INFO: compiled from: StdJdkSerializers.java */
    public static class c extends i0<AtomicLong> {
        public c() {
            super(AtomicLong.class, false);
        }

        @Override // gp.j0, ro.o
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public void f(AtomicLong atomicLong, com.fasterxml.jackson.core.e eVar, ro.a0 a0Var) throws IOException {
            eVar.Z1(atomicLong.get());
        }
    }

    public static Collection<Map.Entry<Class<?>, Object>> a() {
        HashMap map = new HashMap();
        map.put(URL.class, new n0(URL.class));
        map.put(URI.class, new n0(URI.class));
        map.put(Currency.class, new n0(Currency.class));
        map.put(UUID.class, new q0());
        map.put(Pattern.class, new n0(Pattern.class));
        map.put(Locale.class, new n0(Locale.class));
        map.put(AtomicBoolean.class, a.class);
        map.put(AtomicInteger.class, b.class);
        map.put(AtomicLong.class, c.class);
        map.put(File.class, o.class);
        map.put(Class.class, i.class);
        v vVar = v.f32905c;
        map.put(Void.class, vVar);
        map.put(Void.TYPE, vVar);
        return map.entrySet();
    }
}
