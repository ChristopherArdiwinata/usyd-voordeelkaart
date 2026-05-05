package com.ovolab.asw.consumer2.network.network;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CustomRuntimeTypeAdapterFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u0017*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0017B'\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0010\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004J.\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0013\u0018\u00010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0004\u0012\u00020\u00060\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/CustomRuntimeTypeAdapterFactory;", "T", "Lcom/google/gson/TypeAdapterFactory;", "baseType", "Ljava/lang/Class;", "typeFieldName", "", "maintainType", "", "<init>", "(Ljava/lang/Class;Ljava/lang/String;Z)V", "labelToSubtype", "", "subtypeToLabel", "registerSubtype", "type", "label", "create", "Lcom/google/gson/TypeAdapter;", "R", "gson", "Lcom/google/gson/Gson;", "Lcom/google/gson/reflect/TypeToken;", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CustomRuntimeTypeAdapterFactory<T> implements TypeAdapterFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Class<?> baseType;
    private final boolean maintainType;
    private final String typeFieldName;
    private final Map<String, Class<?>> labelToSubtype = new LinkedHashMap();
    private final Map<Class<?>, String> subtypeToLabel = new LinkedHashMap();

    /* JADX INFO: compiled from: CustomRuntimeTypeAdapterFactory.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ,\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0001\u0010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\b¨\u0006\r"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/CustomRuntimeTypeAdapterFactory$Companion;", "", "<init>", "()V", "of", "Lcom/ovolab/asw/consumer2/network/network/CustomRuntimeTypeAdapterFactory;", "T", "baseType", "Ljava/lang/Class;", "typeFieldName", "", "maintainType", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final <T> CustomRuntimeTypeAdapterFactory<T> of(Class<T> baseType, String typeFieldName, boolean maintainType) {
            return new CustomRuntimeTypeAdapterFactory<>(baseType, typeFieldName, maintainType);
        }

        private Companion() {
        }

        public final <T> CustomRuntimeTypeAdapterFactory<T> of(Class<T> baseType, String typeFieldName) {
            return new CustomRuntimeTypeAdapterFactory<>(baseType, typeFieldName, false);
        }

        public final <T> CustomRuntimeTypeAdapterFactory<T> of(Class<T> baseType) {
            return new CustomRuntimeTypeAdapterFactory<>(baseType, "type", false);
        }
    }

    public CustomRuntimeTypeAdapterFactory(Class<?> cls, String str, boolean z11) {
        this.baseType = cls;
        this.typeFieldName = str;
        this.maintainType = z11;
        if (str == null || cls == null) {
            throw null;
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <R> TypeAdapter<R> create(Gson gson, TypeToken<R> type) {
        s.i(gson, "gson");
        s.i(type, "type");
        if (!s.e(type.getRawType(), this.baseType)) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.labelToSubtype.entrySet()) {
            String key = entry.getKey();
            Class<?> value = entry.getValue();
            TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, TypeToken.get((Class) value));
            linkedHashMap.put(key, delegateAdapter);
            linkedHashMap2.put(value, delegateAdapter);
        }
        return new TypeAdapter<R>(this) { // from class: com.ovolab.asw.consumer2.network.network.CustomRuntimeTypeAdapterFactory.create.1
            final /* synthetic */ CustomRuntimeTypeAdapterFactory<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // com.google.gson.TypeAdapter
            /* JADX INFO: renamed from: read */
            public R read2(JsonReader in2) throws IOException {
                s.i(in2, "in");
                JsonElement jsonElement = Streams.parse(in2);
                JsonElement jsonElementRemove = ((CustomRuntimeTypeAdapterFactory) this.this$0).maintainType ? jsonElement.getAsJsonObject().get(((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName) : jsonElement.getAsJsonObject().remove(((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName);
                if (jsonElementRemove != null) {
                    TypeAdapter<?> typeAdapter = linkedHashMap.get(jsonElementRemove.getAsString());
                    if (typeAdapter == null) {
                        return null;
                    }
                    return (R) typeAdapter.fromJsonTree(jsonElement);
                }
                throw new JsonParseException("cannot deserialize " + ((CustomRuntimeTypeAdapterFactory) this.this$0).baseType + " because it does not define a field named " + ((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter out, R value2) throws IOException {
                s.i(out, "out");
                s.f(value2);
                Class<?> cls = value2.getClass();
                String str = (String) ((CustomRuntimeTypeAdapterFactory) this.this$0).subtypeToLabel.get(cls);
                TypeAdapter<?> typeAdapter = linkedHashMap2.get(cls);
                if (typeAdapter == null) {
                    return;
                }
                JsonObject asJsonObject = typeAdapter.toJsonTree(value2).getAsJsonObject();
                if (((CustomRuntimeTypeAdapterFactory) this.this$0).maintainType) {
                    Streams.write(asJsonObject, out);
                    return;
                }
                JsonObject jsonObject = new JsonObject();
                if (asJsonObject.has(((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName)) {
                    throw new JsonParseException("cannot serialize " + cls.getName() + " because it already defines a field named " + ((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName);
                }
                jsonObject.add(((CustomRuntimeTypeAdapterFactory) this.this$0).typeFieldName, new JsonPrimitive(str));
                for (Map.Entry<String, JsonElement> entry2 : asJsonObject.entrySet()) {
                    s.f(entry2);
                    jsonObject.add(entry2.getKey(), entry2.getValue());
                }
                Streams.write(jsonObject, out);
            }
        }.nullSafe();
    }

    public final CustomRuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> type, String label) {
        if (type == null || label == null) {
            throw null;
        }
        if (!this.subtypeToLabel.containsKey(type) && !this.labelToSubtype.containsKey(label)) {
            this.labelToSubtype.put(label, type);
            this.subtypeToLabel.put(type, label);
            return this;
        }
        throw new IllegalArgumentException(("types (" + type + ") and labels (" + label + ") must be unique").toString());
    }

    public final CustomRuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> type) {
        s.i(type, "type");
        return registerSubtype(type, type.getSimpleName());
    }
}
