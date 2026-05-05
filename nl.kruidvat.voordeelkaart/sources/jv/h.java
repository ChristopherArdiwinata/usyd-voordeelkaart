package jv;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import jv.h;

/* JADX INFO: compiled from: ProtobufEncoder.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, gv.c<?>> f42760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, gv.e<?>> f42761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gv.c<Object> f42762c;

    /* JADX INFO: compiled from: ProtobufEncoder.java */
    public static final class a implements hv.b<a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final gv.c<Object> f42763d = new gv.c() { // from class: jv.g
            @Override // gv.c
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (gv.d) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, gv.c<?>> f42764a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, gv.e<?>> f42765b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private gv.c<Object> f42766c = f42763d;

        public static /* synthetic */ void b(Object obj, gv.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f42764a), new HashMap(this.f42765b), this.f42766c);
        }

        @NonNull
        public a d(@NonNull hv.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // hv.b
        @NonNull
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public <U> a a(@NonNull Class<U> cls, @NonNull gv.c<? super U> cVar) {
            this.f42764a.put(cls, cVar);
            this.f42765b.remove(cls);
            return this;
        }
    }

    h(Map<Class<?>, gv.c<?>> map, Map<Class<?>, gv.e<?>> map2, gv.c<Object> cVar) {
        this.f42760a = map;
        this.f42761b = map2;
        this.f42762c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(@NonNull Object obj, @NonNull OutputStream outputStream) throws IOException {
        new f(outputStream, this.f42760a, this.f42761b, this.f42762c).t(obj);
    }

    @NonNull
    public byte[] c(@NonNull Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
