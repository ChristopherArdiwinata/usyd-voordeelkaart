package kotlin;

import c6.TextFieldValue;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: UndoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lc3/w6;", "", "", "maxStoredCharacters", "<init>", "(I)V", "Ll30/j0;", "d", "()V", "Lc6/t0;", "value", "", "now", "e", "(Lc6/t0;J)V", "a", "b", "(Lc6/t0;)V", "g", "()Lc6/t0;", "c", "I", "getMaxStoredCharacters", "()I", "Lc3/w6$a;", "Lc3/w6$a;", "undoStack", "redoStack", "storedCharacters", "Ljava/lang/Long;", "lastSnapshot", "", "f", "Z", "forceNextSnapshot", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int maxStoredCharacters;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a undoStack;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a redoStack;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int storedCharacters;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Long lastSnapshot;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean forceNextSnapshot;

    /* JADX INFO: compiled from: UndoManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lc3/w6$a;", "", "next", "Lc6/t0;", "value", "<init>", "(Lc3/w6$a;Lc6/t0;)V", "a", "Lc3/w6$a;", "()Lc3/w6$a;", "c", "(Lc3/w6$a;)V", "b", "Lc6/t0;", "()Lc6/t0;", "d", "(Lc6/t0;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private a next;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private TextFieldValue value;

        public a(a aVar, TextFieldValue textFieldValue) {
            this.next = aVar;
            this.value = textFieldValue;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getNext() {
            return this.next;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextFieldValue getValue() {
            return this.value;
        }

        public final void c(a aVar) {
            this.next = aVar;
        }

        public final void d(TextFieldValue textFieldValue) {
            this.value = textFieldValue;
        }
    }

    public w6() {
        this(0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d() {
        /*
            r3 = this;
            c3.w6$a r0 = r3.undoStack
            r1 = 0
            if (r0 == 0) goto La
            c3.w6$a r2 = r0.getNext()
            goto Lb
        La:
            r2 = r1
        Lb:
            if (r2 != 0) goto Le
            goto L28
        Le:
            if (r0 == 0) goto L1b
            c3.w6$a r2 = r0.getNext()
            if (r2 == 0) goto L1b
            c3.w6$a r2 = r2.getNext()
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto L23
            c3.w6$a r0 = r0.getNext()
            goto Le
        L23:
            if (r0 == 0) goto L28
            r0.c(r1)
        L28:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.w6.d():void");
    }

    public static /* synthetic */ void f(w6 w6Var, TextFieldValue textFieldValue, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = y6.a();
        }
        w6Var.e(textFieldValue, j11);
    }

    public final void a() {
        this.forceNextSnapshot = true;
    }

    public final void b(TextFieldValue value) {
        TextFieldValue value2;
        this.forceNextSnapshot = false;
        a aVar = this.undoStack;
        if (s.e(value, aVar != null ? aVar.getValue() : null)) {
            return;
        }
        String strL = value.l();
        a aVar2 = this.undoStack;
        if (s.e(strL, (aVar2 == null || (value2 = aVar2.getValue()) == null) ? null : value2.l())) {
            a aVar3 = this.undoStack;
            if (aVar3 != null) {
                aVar3.d(value);
                return;
            }
            return;
        }
        this.undoStack = new a(this.undoStack, value);
        this.redoStack = null;
        int length = this.storedCharacters + value.l().length();
        this.storedCharacters = length;
        if (length > this.maxStoredCharacters) {
            d();
        }
    }

    public final TextFieldValue c() {
        a aVar = this.redoStack;
        if (aVar == null) {
            return null;
        }
        this.redoStack = aVar.getNext();
        this.undoStack = new a(this.undoStack, aVar.getValue());
        this.storedCharacters += aVar.getValue().l().length();
        return aVar.getValue();
    }

    public final void e(TextFieldValue value, long now) {
        if (!this.forceNextSnapshot) {
            Long l11 = this.lastSnapshot;
            if (now <= (l11 != null ? l11.longValue() : 0L) + ((long) x6.a())) {
                return;
            }
        }
        this.lastSnapshot = Long.valueOf(now);
        b(value);
    }

    public final TextFieldValue g() {
        a next;
        a aVar = this.undoStack;
        if (aVar == null || (next = aVar.getNext()) == null) {
            return null;
        }
        this.undoStack = next;
        this.storedCharacters -= aVar.getValue().l().length();
        this.redoStack = new a(this.redoStack, aVar.getValue());
        return next.getValue();
    }

    public w6(int i11) {
        this.maxStoredCharacters = i11;
    }

    public /* synthetic */ w6(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 100000 : i11);
    }
}
