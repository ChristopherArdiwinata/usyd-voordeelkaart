package hk0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import gk0.h;
import java.io.IOException;
import ve0.e0;

/* JADX INFO: compiled from: GsonResponseBodyConverter.java */
/* JADX INFO: loaded from: classes6.dex */
final class c<T> implements h<e0, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f35328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f35329b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f35328a = gson;
        this.f35329b = typeAdapter;
    }

    @Override // gk0.h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T convert(e0 e0Var) throws IOException {
        JsonReader jsonReaderNewJsonReader = this.f35328a.newJsonReader(e0Var.g());
        try {
            T t11 = this.f35329b.read2(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return t11;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            e0Var.close();
        }
    }
}
