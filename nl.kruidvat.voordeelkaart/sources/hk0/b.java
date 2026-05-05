package hk0;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import gk0.h;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import jf0.e;
import jf0.f;
import ve0.c0;
import ve0.x;

/* JADX INFO: compiled from: GsonRequestBodyConverter.java */
/* JADX INFO: loaded from: classes6.dex */
final class b<T> implements h<T, c0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final x f35324d = x.e("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f35325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f35326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35327c;

    b(Gson gson, TypeAdapter<T> typeAdapter, boolean z11) {
        this.f35325a = gson;
        this.f35326b = typeAdapter;
        this.f35327c = z11;
    }

    static <T> void b(f fVar, Gson gson, TypeAdapter<T> typeAdapter, T t11) throws IOException {
        JsonWriter jsonWriterNewJsonWriter = gson.newJsonWriter(new OutputStreamWriter(fVar.L1(), StandardCharsets.UTF_8));
        typeAdapter.write(jsonWriterNewJsonWriter, t11);
        jsonWriterNewJsonWriter.close();
    }

    @Override // gk0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c0 convert(T t11) throws IOException {
        if (this.f35327c) {
            return new d(this.f35325a, this.f35326b, t11);
        }
        e eVar = new e();
        b(eVar, this.f35325a, this.f35326b, t11);
        return c0.create(f35324d, eVar.v0());
    }
}
