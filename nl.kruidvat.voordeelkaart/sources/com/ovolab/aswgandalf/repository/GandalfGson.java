package com.ovolab.aswgandalf.repository;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: com.ovolab.aswgandalf.repository.d, reason: from toString */
/* JADX INFO: compiled from: UtilsExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/ovolab/aswgandalf/repository/d;", "", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/google/gson/Gson;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/gson/Gson;", "()Lcom/google/gson/Gson;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfGson {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Gson gson;

    public GandalfGson(Gson gson) {
        s.i(gson, "gson");
        this.gson = gson;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Gson getGson() {
        return this.gson;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfGson) && s.e(this.gson, ((GandalfGson) other).gson);
    }

    public int hashCode() {
        return this.gson.hashCode();
    }

    public String toString() {
        return "GandalfGson(gson=" + this.gson + ')';
    }
}
