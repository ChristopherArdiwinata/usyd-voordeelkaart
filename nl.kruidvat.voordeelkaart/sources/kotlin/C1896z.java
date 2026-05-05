package kotlin;

import android.os.Bundle;
import ba.b;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavArgument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001dB;\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b \u0010#R\u001a\u0010&\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Le9/z;", "", "Le9/y1;", "type", "", "isNullable", "defaultValue", "defaultValuePresent", "unknownDefaultValuePresent", "<init>", "(Le9/y1;ZLjava/lang/Object;ZZ)V", "", "name", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "Ll30/j0;", "e", "(Ljava/lang/String;Landroid/os/Bundle;)V", "f", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Le9/y1;", "()Le9/y1;", "b", "Z", "d", "()Z", "c", "isDefaultValuePresent", "isDefaultValueUnknown", "Ljava/lang/Object;", "getDefaultValue", "()Ljava/lang/Object;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1896z {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC1895y1<Object> type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isNullable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isDefaultValuePresent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isDefaultValueUnknown;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Object defaultValue;

    /* JADX INFO: renamed from: e9.z$a */
    /* JADX INFO: compiled from: NavArgument.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0016\u0010\u0010\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0019"}, d2 = {"Le9/z$a;", "", "<init>", "()V", "T", "Le9/y1;", "type", "d", "(Le9/y1;)Le9/z$a;", "", "isNullable", "c", "(Z)Le9/z$a;", "defaultValue", "b", "(Ljava/lang/Object;)Le9/z$a;", "unknownDefaultValuePresent", "e", "Le9/z;", "a", "()Le9/z;", "Le9/y1;", "Z", "Ljava/lang/Object;", "defaultValuePresent", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private AbstractC1895y1<Object> type;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private boolean isNullable;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Object defaultValue;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean defaultValuePresent;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private boolean unknownDefaultValuePresent;

        public final C1896z a() {
            AbstractC1895y1<Object> abstractC1895y1C = this.type;
            if (abstractC1895y1C == null) {
                abstractC1895y1C = AbstractC1895y1.INSTANCE.c(this.defaultValue);
                s.g(abstractC1895y1C, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            return new C1896z(abstractC1895y1C, this.isNullable, this.defaultValue, this.defaultValuePresent, this.unknownDefaultValuePresent);
        }

        public final a b(Object defaultValue) {
            this.defaultValue = defaultValue;
            this.defaultValuePresent = true;
            return this;
        }

        public final a c(boolean isNullable) {
            this.isNullable = isNullable;
            return this;
        }

        public final <T> a d(AbstractC1895y1<T> type) {
            s.i(type, "type");
            this.type = type;
            return this;
        }

        public final a e(boolean unknownDefaultValuePresent) {
            this.unknownDefaultValuePresent = unknownDefaultValuePresent;
            return this;
        }
    }

    public C1896z(AbstractC1895y1<Object> type, boolean z11, Object obj, boolean z12, boolean z13) {
        s.i(type, "type");
        if (!type.getIsNullableAllowed() && z11) {
            throw new IllegalArgumentException((type.getName() + " does not allow nullable values").toString());
        }
        if (!z11 && z12 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.getName() + " has null value but is not nullable.").toString());
        }
        this.type = type;
        this.isNullable = z11;
        this.defaultValue = obj;
        this.isDefaultValuePresent = z12 || z13;
        this.isDefaultValueUnknown = z13;
    }

    public final AbstractC1895y1<Object> a() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDefaultValuePresent() {
        return this.isDefaultValuePresent;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsDefaultValueUnknown() {
        return this.isDefaultValueUnknown;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsNullable() {
        return this.isNullable;
    }

    public final void e(String name, Bundle bundle) {
        Object obj;
        s.i(name, "name");
        s.i(bundle, "bundle");
        if (!this.isDefaultValuePresent || (obj = this.defaultValue) == null) {
            return;
        }
        this.type.h(bundle, name, obj);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other != null && C1896z.class == other.getClass()) {
            C1896z c1896z = (C1896z) other;
            if (this.isNullable != c1896z.isNullable || this.isDefaultValuePresent != c1896z.isDefaultValuePresent || !s.e(this.type, c1896z.type)) {
                return false;
            }
            Object obj = this.defaultValue;
            if (obj != null) {
                return s.e(obj, c1896z.defaultValue);
            }
            if (c1896z.defaultValue == null) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(String name, Bundle bundle) {
        s.i(name, "name");
        s.i(bundle, "bundle");
        if (!this.isNullable) {
            Bundle bundleA = b.a(bundle);
            if (b.b(bundleA, name) && b.y(bundleA, name)) {
                return false;
            }
        }
        try {
            this.type.a(bundle, name);
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public int hashCode() {
        int iHashCode = ((((this.type.hashCode() * 31) + (this.isNullable ? 1 : 0)) * 31) + (this.isDefaultValuePresent ? 1 : 0)) * 31;
        Object obj = this.defaultValue;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o0.c(C1896z.class).u());
        sb2.append(" Type: " + this.type);
        sb2.append(" Nullable: " + this.isNullable);
        if (this.isDefaultValuePresent) {
            sb2.append(" DefaultValue: " + this.defaultValue);
        }
        String string = sb2.toString();
        s.h(string, "toString(...)");
        return string;
    }
}
