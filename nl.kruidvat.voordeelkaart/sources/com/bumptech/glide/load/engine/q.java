package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes3.dex */
public class q<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f14251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n7.d<List<Throwable>> f14252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends i<Data, ResourceType, Transcode>> f14253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f14254d;

    public q(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, n7.d<List<Throwable>> dVar) {
        this.f14251a = cls;
        this.f14252b = dVar;
        this.f14253c = (List) fo.k.d(list);
        this.f14254d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private ln.c<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, @NonNull jn.g gVar, int i11, int i12, i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f14253c.size();
        ln.c<Transcode> cVarA = null;
        for (int i13 = 0; i13 < size; i13++) {
            try {
                cVarA = this.f14253c.get(i13).a(eVar, i11, i12, gVar, aVar);
            } catch (GlideException e11) {
                list.add(e11);
            }
            if (cVarA != null) {
                break;
            }
        }
        if (cVarA != null) {
            return cVarA;
        }
        throw new GlideException(this.f14254d, new ArrayList(list));
    }

    public ln.c<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, @NonNull jn.g gVar, int i11, int i12, i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) fo.k.e(this.f14252b.b());
        try {
            return b(eVar, gVar, i11, i12, aVar, list);
        } finally {
            this.f14252b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14253c.toArray()) + '}';
    }
}
