package x70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import y70.o0;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0017\u0010\f¨\u0006\u001d"}, d2 = {"Lx70/u;", "Lx70/e0;", "", "body", "", "isString", "Lu70/f;", "coerceToInlineType", "<init>", "(Ljava/lang/Object;ZLu70/f;)V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "c", "()Z", "b", "Lu70/f;", "d", "()Lu70/f;", "Ljava/lang/String;", "content", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isString;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final u70.f coerceToInlineType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String content;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Object body, boolean z11, u70.f fVar) {
        super(null);
        kotlin.jvm.internal.s.i(body, "body");
        this.isString = z11;
        this.coerceToInlineType = fVar;
        this.content = body.toString();
        if (fVar != null && !fVar.h()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    @Override // x70.e0
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getContent() {
        return this.content;
    }

    @Override // x70.e0
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getIsString() {
        return this.isString;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final u70.f getCoerceToInlineType() {
        return this.coerceToInlineType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || u.class != other.getClass()) {
            return false;
        }
        u uVar = (u) other;
        return getIsString() == uVar.getIsString() && kotlin.jvm.internal.s.e(getContent(), uVar.getContent());
    }

    public int hashCode() {
        return (Boolean.hashCode(getIsString()) * 31) + getContent().hashCode();
    }

    @Override // x70.e0
    public String toString() {
        if (!getIsString()) {
            return getContent();
        }
        StringBuilder sb2 = new StringBuilder();
        o0.c(sb2, getContent());
        return sb2.toString();
    }

    public /* synthetic */ u(Object obj, boolean z11, u70.f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z11, (i11 & 4) != 0 ? null : fVar);
    }
}
