package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NamedNavArgument.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Le9/s;", "", "", "name", "Le9/z;", "argument", "<init>", "(Ljava/lang/String;Le9/z;)V", "a", "()Ljava/lang/String;", "b", "()Le9/z;", "Ljava/lang/String;", "d", "Le9/z;", "c", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1874s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C1896z argument;

    public C1874s(String name, C1896z argument) {
        s.i(name, "name");
        s.i(argument, "argument");
        this.name = name;
        this.argument = argument;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C1896z getArgument() {
        return this.argument;
    }

    public final C1896z c() {
        return this.argument;
    }

    public final String d() {
        return this.name;
    }
}
