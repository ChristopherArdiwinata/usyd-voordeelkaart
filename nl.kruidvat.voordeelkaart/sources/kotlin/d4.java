package kotlin;

import com.adyen.threeds2.R;
import f3.e;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.i1;
import kotlin.j1;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lc3/d4;", "", "", "key", "Lc3/j1;", "stringId", "Lc3/i1;", "drawableId", "<init>", "(Ljava/lang/String;ILjava/lang/Object;II)V", "", "h", "(Lz3/q;I)Ljava/lang/String;", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "I", "d", "()I", "b", "Cut", "Copy", "Paste", "SelectAll", "Autofill", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d4 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ d4[] $VALUES;
    public static final d4 Autofill;
    public static final d4 Copy;
    public static final d4 Cut;
    public static final d4 Paste;
    public static final d4 SelectAll;
    private final int drawableId;
    private final Object key;
    private final int stringId;

    static {
        e eVar = e.f27116a;
        Object objC = eVar.c();
        j1.Companion companion = j1.INSTANCE;
        int iC = companion.c();
        i1.Companion companion2 = i1.INSTANCE;
        Cut = new d4("Cut", 0, objC, iC, companion2.b());
        Copy = new d4("Copy", 1, eVar.b(), companion.b(), companion2.a());
        Paste = new d4("Paste", 2, eVar.d(), companion.d(), companion2.c());
        SelectAll = new d4("SelectAll", 3, eVar.e(), companion.e(), companion2.d());
        Autofill = new d4("Autofill", 4, eVar.a(), companion.a(), companion2.e());
        d4[] d4VarArrA = a();
        $VALUES = d4VarArrA;
        $ENTRIES = b.a(d4VarArrA);
    }

    private d4(String str, int i11, Object obj, int i12, int i13) {
        this.key = obj;
        this.stringId = i12;
        this.drawableId = i13;
    }

    private static final /* synthetic */ d4[] a() {
        return new d4[]{Cut, Copy, Paste, SelectAll, Autofill};
    }

    public static d4 valueOf(String str) {
        return (d4) Enum.valueOf(d4.class, str);
    }

    public static d4[] values() {
        return (d4[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDrawableId() {
        return this.drawableId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Object getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getStringId() {
        return this.stringId;
    }

    public final String h(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(479426150, i11, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (CommonContextMenuArea.kt:178)");
        }
        String strA = k1.a(this.stringId, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return strA;
    }
}
