package hk0;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import jf0.f;
import ve0.c0;
import ve0.x;

/* JADX INFO: compiled from: GsonStreamingRequestBody.java */
/* JADX INFO: loaded from: classes6.dex */
final class d<T> extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f35330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f35331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f35332c;

    public d(Gson gson, TypeAdapter<T> typeAdapter, T t11) {
        this.f35330a = gson;
        this.f35331b = typeAdapter;
        this.f35332c = t11;
    }

    @Override // ve0.c0
    /* JADX INFO: renamed from: contentType */
    public x getContentType() {
        return b.f35324d;
    }

    @Override // ve0.c0
    public void writeTo(f fVar) throws IOException {
        b.b(fVar, this.f35330a, this.f35331b, this.f35332c);
    }
}
