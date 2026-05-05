package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes3.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f14175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends jn.i<DataType, ResourceType>> f14176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final wn.e<ResourceType, Transcode> f14177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n7.d<List<Throwable>> f14178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f14179e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        @NonNull
        ln.c<ResourceType> a(@NonNull ln.c<ResourceType> cVar);
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends jn.i<DataType, ResourceType>> list, wn.e<ResourceType, Transcode> eVar, n7.d<List<Throwable>> dVar) {
        this.f14175a = cls;
        this.f14176b = list;
        this.f14177c = eVar;
        this.f14178d = dVar;
        this.f14179e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    @NonNull
    private ln.c<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull jn.g gVar) throws GlideException {
        List<Throwable> list = (List) fo.k.e(this.f14178d.b());
        try {
            return c(eVar, i11, i12, gVar, list);
        } finally {
            this.f14178d.a(list);
        }
    }

    @NonNull
    private ln.c<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull jn.g gVar, List<Throwable> list) throws GlideException {
        int size = this.f14176b.size();
        ln.c<ResourceType> cVarB = null;
        for (int i13 = 0; i13 < size; i13++) {
            jn.i<DataType, ResourceType> iVar = this.f14176b.get(i13);
            try {
                if (iVar.a(eVar.a(), gVar)) {
                    cVarB = iVar.b(eVar.a(), i11, i12, gVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e11) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + iVar, e11);
                }
                list.add(e11);
            }
            if (cVarB != null) {
                break;
            }
        }
        if (cVarB != null) {
            return cVarB;
        }
        throw new GlideException(this.f14179e, new ArrayList(list));
    }

    public ln.c<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i11, int i12, @NonNull jn.g gVar, a<ResourceType> aVar) throws GlideException {
        return this.f14177c.a(aVar.a(b(eVar, i11, i12, gVar)), gVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f14175a + ", decoders=" + this.f14176b + ", transcoder=" + this.f14177c + '}';
    }
}
