package com.ovolab.asw.consumer2.network.network.services;

import com.adyen.threeds2.R;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.ovolab.asw.consumer2.network.model.ExcludeDeserialize;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: AnnotationDeserializationExclusionStrategy.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/services/AnnotationDeserializationExclusionStrategy;", "Lcom/google/gson/ExclusionStrategy;", "<init>", "()V", "shouldSkipField", "", "f", "Lcom/google/gson/FieldAttributes;", "shouldSkipClass", "clazz", "Ljava/lang/Class;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AnnotationDeserializationExclusionStrategy implements ExclusionStrategy {
    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipClass(Class<?> clazz) {
        return false;
    }

    @Override // com.google.gson.ExclusionStrategy
    public boolean shouldSkipField(FieldAttributes f11) {
        s.i(f11, "f");
        return f11.getAnnotation(ExcludeDeserialize.class) != null;
    }
}
