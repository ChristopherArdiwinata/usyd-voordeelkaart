package com.ovolab.asw.consumer2.network.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import g40.d;
import g40.n;
import h40.b;
import java.io.IOException;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import y30.a;

/* JADX INFO: compiled from: GsonNullableTypeAdapterFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\b\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/GsonNullableTypeAdapterFactory;", "Lcom/google/gson/TypeAdapterFactory;", "<init>", "()V", "create", "Lcom/google/gson/TypeAdapter;", "T", "", "gson", "Lcom/google/gson/Gson;", "type", "Lcom/google/gson/reflect/TypeToken;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class GsonNullableTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, final TypeToken<T> type) {
        s.i(gson, "gson");
        s.i(type, "type");
        final TypeAdapter<T> typeAdapterNullSafe = gson.getDelegateAdapter(this, type).nullSafe();
        Annotation[] declaredAnnotations = type.getRawType().getDeclaredAnnotations();
        s.h(declaredAnnotations, "getDeclaredAnnotations(...)");
        int length = declaredAnnotations.length;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = true;
                break;
            }
            if (s.e(a.a(declaredAnnotations[i11]).t(), "kotlin.Metadata")) {
                break;
            }
            i11++;
        }
        final boolean zE = s.e(type.getRawType().getName(), "java.util.List");
        if (!z11 || zE) {
            return new TypeAdapter<T>() { // from class: com.ovolab.asw.consumer2.network.model.GsonNullableTypeAdapterFactory.create.1
                @Override // com.google.gson.TypeAdapter
                /* JADX INFO: renamed from: read */
                public T read2(JsonReader input) throws IOException {
                    s.i(input, "input");
                    if (zE && input.peek() == JsonToken.BEGIN_OBJECT) {
                        input.skipValue();
                        return null;
                    }
                    T t11 = typeAdapterNullSafe.read2(input);
                    if (t11 != null) {
                        d dVarA = o0.a(type.getRawType());
                        s.h(dVarA, "createKotlinClass(...)");
                        for (n nVar : b.a(dVarA)) {
                            if (!nVar.getReturnType().e() && nVar.get(t11) == null) {
                                throw new JsonParseException("Value of non-nullable member [" + nVar.getName() + "] cannot be null");
                            }
                        }
                    }
                    return t11;
                }

                @Override // com.google.gson.TypeAdapter
                public void write(JsonWriter out, T value) throws IOException {
                    s.i(out, "out");
                    typeAdapterNullSafe.write(out, value);
                }
            };
        }
        return null;
    }
}
