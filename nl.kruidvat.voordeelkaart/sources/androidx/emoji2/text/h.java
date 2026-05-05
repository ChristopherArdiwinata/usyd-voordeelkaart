package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.NonNull;
import androidx.emoji2.text.e;
import androidx.emoji2.text.m;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: classes3.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final e.j f6858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final m f6859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private e.InterfaceC0080e f6860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f6861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f6862e;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static final class a {
        static int a(CharSequence charSequence, int i11, int i12) {
            int length = charSequence.length();
            if (i11 < 0 || length < i11 || i12 < 0) {
                return -1;
            }
            while (true) {
                boolean z11 = false;
                while (i12 != 0) {
                    i11--;
                    if (i11 < 0) {
                        return z11 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i11);
                    if (z11) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i12--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i12--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z11 = true;
                    }
                }
                return i11;
            }
        }

        static int b(CharSequence charSequence, int i11, int i12) {
            int length = charSequence.length();
            if (i11 < 0 || length < i11 || i12 < 0) {
                return -1;
            }
            while (true) {
                boolean z11 = false;
                while (i12 != 0) {
                    if (i11 >= length) {
                        if (z11) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i11);
                    if (z11) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i12--;
                        i11++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i12--;
                        i11++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11++;
                        z11 = true;
                    }
                }
                return i11;
            }
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class b implements c<q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public q f6863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e.j f6864b;

        b(q qVar, e.j jVar) {
            this.f6863a = qVar;
            this.f6864b = jVar;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean b(@NonNull CharSequence charSequence, int i11, int i12, o oVar) {
            if (oVar.k()) {
                return true;
            }
            if (this.f6863a == null) {
                this.f6863a = new q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f6863a.setSpan(this.f6864b.a(oVar), i11, i12, 33);
            return true;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q a() {
            return this.f6863a;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private interface c<T> {
        T a();

        boolean b(@NonNull CharSequence charSequence, int i11, int i12, o oVar);
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6869a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m.a f6870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private m.a f6871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private m.a f6872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f6874f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f6875g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f6876h;

        f(m.a aVar, boolean z11, int[] iArr) {
            this.f6870b = aVar;
            this.f6871c = aVar;
            this.f6875g = z11;
            this.f6876h = iArr;
        }

        private static boolean d(int i11) {
            return i11 == 65039;
        }

        private static boolean f(int i11) {
            return i11 == 65038;
        }

        private int g() {
            this.f6869a = 1;
            this.f6871c = this.f6870b;
            this.f6874f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f6871c.b().j() || d(this.f6873e)) {
                return true;
            }
            if (this.f6875g) {
                if (this.f6876h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f6876h, this.f6871c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i11) {
            m.a aVarA = this.f6871c.a(i11);
            int iG = 2;
            if (this.f6869a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f6869a = 2;
                    this.f6871c = aVarA;
                    this.f6874f = 1;
                }
            } else if (aVarA != null) {
                this.f6871c = aVarA;
                this.f6874f++;
            } else if (f(i11)) {
                iG = g();
            } else if (!d(i11)) {
                if (this.f6871c.b() != null) {
                    iG = 3;
                    if (this.f6874f != 1 || h()) {
                        this.f6872d = this.f6871c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f6873e = i11;
            return iG;
        }

        o b() {
            return this.f6871c.b();
        }

        o c() {
            return this.f6872d.b();
        }

        boolean e() {
            if (this.f6869a != 2 || this.f6871c.b() == null) {
                return false;
            }
            return this.f6874f > 1 || h();
        }
    }

    h(@NonNull m mVar, @NonNull e.j jVar, @NonNull e.InterfaceC0080e interfaceC0080e, boolean z11, int[] iArr, @NonNull Set<int[]> set) {
        this.f6858a = jVar;
        this.f6859b = mVar;
        this.f6860c = interfaceC0080e;
        this.f6861d = z11;
        this.f6862e = iArr;
        i(set);
    }

    private static boolean a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z11) {
        i[] iVarArr;
        if (h(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!g(selectionStart, selectionEnd) && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
            for (i iVar : iVarArr) {
                int spanStart = editable.getSpanStart(iVar);
                int spanEnd = editable.getSpanEnd(iVar);
                if ((z11 && spanStart == selectionStart) || ((!z11 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean d(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i11, int i12, boolean z11) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i11 >= 0 && i12 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (g(selectionStart, selectionEnd)) {
                return false;
            }
            if (z11) {
                iMax = a.a(editable, selectionStart, Math.max(i11, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i12, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i11, 0);
                iMin = Math.min(selectionEnd + i12, editable.length());
            }
            i[] iVarArr = (i[]) editable.getSpans(iMax, iMin, i.class);
            if (iVarArr != null && iVarArr.length > 0) {
                for (i iVar : iVarArr) {
                    int spanStart = editable.getSpanStart(iVar);
                    int spanEnd = editable.getSpanEnd(iVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean e(@NonNull Editable editable, int i11, @NonNull KeyEvent keyEvent) {
        if (!(i11 != 67 ? i11 != 112 ? false : a(editable, keyEvent, true) : a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean f(CharSequence charSequence, int i11, int i12, o oVar) {
        if (oVar.d() == 0) {
            oVar.m(this.f6860c.a(charSequence, i11, i12, oVar.h()));
        }
        return oVar.d() == 2;
    }

    private static boolean g(int i11, int i12) {
        return i11 == -1 || i12 == -1 || i11 != i12;
    }

    private static boolean h(@NonNull KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void i(@NonNull Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            k(str, 0, str.length(), 1, true, new e(str));
        }
    }

    private <T> T k(@NonNull CharSequence charSequence, int i11, int i12, int i13, boolean z11, c<T> cVar) {
        int iCharCount;
        f fVar = new f(this.f6859b.f(), this.f6861d, this.f6862e);
        int i14 = 0;
        boolean zB = true;
        int iCodePointAt = Character.codePointAt(charSequence, i11);
        loop0: while (true) {
            iCharCount = i11;
            while (i11 < i12 && i14 < i13 && zB) {
                int iA = fVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i12) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i11 = iCharCount;
                } else if (iA == 2) {
                    i11 += Character.charCount(iCodePointAt);
                    if (i11 < i12) {
                        iCodePointAt = Character.codePointAt(charSequence, i11);
                    }
                } else if (iA == 3) {
                    if (z11 || !f(charSequence, iCharCount, i11, fVar.c())) {
                        zB = cVar.b(charSequence, iCharCount, i11, fVar.c());
                        i14++;
                    }
                }
            }
            break loop0;
        }
        if (fVar.e() && i14 < i13 && zB && (z11 || !f(charSequence, iCharCount, i11, fVar.b()))) {
            cVar.b(charSequence, iCharCount, i11, fVar.b());
        }
        return cVar.a();
    }

    int b(@NonNull CharSequence charSequence, int i11) {
        if (i11 < 0 || i11 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i11, i11 + 1, i.class);
            if (iVarArr.length > 0) {
                return spanned.getSpanEnd(iVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i11 - 16), Math.min(charSequence.length(), i11 + 16), Integer.MAX_VALUE, true, new d(i11))).f6867c;
    }

    int c(@NonNull CharSequence charSequence, int i11) {
        if (i11 < 0 || i11 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            i[] iVarArr = (i[]) spanned.getSpans(i11, i11 + 1, i.class);
            if (iVarArr.length > 0) {
                return spanned.getSpanStart(iVarArr[0]);
            }
        }
        return ((d) k(charSequence, Math.max(0, i11 - 16), Math.min(charSequence.length(), i11 + 16), Integer.MAX_VALUE, true, new d(i11))).f6866b;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0069, B:44:0x0085, B:19:0x0031), top: B:66:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.CharSequence j(@androidx.annotation.NonNull java.lang.CharSequence r11, int r12, int r13, int r14, boolean r15) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r1 = r11 instanceof androidx.emoji2.text.n
            if (r1 == 0) goto La
            r0 = r11
            androidx.emoji2.text.n r0 = (androidx.emoji2.text.n) r0
            r0.a()
        La:
            java.lang.Class<androidx.emoji2.text.i> r0 = androidx.emoji2.text.i.class
            if (r1 != 0) goto L31
            boolean r2 = r11 instanceof android.text.Spannable     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L13
            goto L31
        L13:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L2f
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch: java.lang.Throwable -> L2a
            int r3 = r12 + (-1)
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r0)     // Catch: java.lang.Throwable -> L2a
            if (r2 > r13) goto L2f
            androidx.emoji2.text.q r2 = new androidx.emoji2.text.q     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L2a
            goto L39
        L2a:
            r0 = move-exception
            r12 = r0
            r3 = r11
            goto Lba
        L2f:
            r2 = 0
            goto L39
        L31:
            androidx.emoji2.text.q r2 = new androidx.emoji2.text.q     // Catch: java.lang.Throwable -> Lb0
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch: java.lang.Throwable -> Lb0
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lb0
        L39:
            r3 = 0
            if (r2 == 0) goto L65
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r0)     // Catch: java.lang.Throwable -> L2a
            androidx.emoji2.text.i[] r4 = (androidx.emoji2.text.i[]) r4     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            if (r5 <= 0) goto L65
            int r5 = r4.length     // Catch: java.lang.Throwable -> L2a
            r6 = r3
        L49:
            if (r6 >= r5) goto L65
            r7 = r4[r6]     // Catch: java.lang.Throwable -> L2a
            int r8 = r2.getSpanStart(r7)     // Catch: java.lang.Throwable -> L2a
            int r9 = r2.getSpanEnd(r7)     // Catch: java.lang.Throwable -> L2a
            if (r8 == r13) goto L5a
            r2.removeSpan(r7)     // Catch: java.lang.Throwable -> L2a
        L5a:
            int r12 = java.lang.Math.min(r8, r12)     // Catch: java.lang.Throwable -> L2a
            int r13 = java.lang.Math.max(r9, r13)     // Catch: java.lang.Throwable -> L2a
            int r6 = r6 + 1
            goto L49
        L65:
            r4 = r12
            r5 = r13
            if (r4 == r5) goto L6f
            int r12 = r11.length()     // Catch: java.lang.Throwable -> Lb0
            if (r4 < r12) goto L71
        L6f:
            r3 = r11
            goto Lb3
        L71:
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r12) goto L84
            if (r2 == 0) goto L84
            int r12 = r2.length()     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r12 = r2.getSpans(r3, r12, r0)     // Catch: java.lang.Throwable -> L2a
            androidx.emoji2.text.i[] r12 = (androidx.emoji2.text.i[]) r12     // Catch: java.lang.Throwable -> L2a
            int r12 = r12.length     // Catch: java.lang.Throwable -> L2a
            int r14 = r14 - r12
        L84:
            r6 = r14
            androidx.emoji2.text.h$b r8 = new androidx.emoji2.text.h$b     // Catch: java.lang.Throwable -> Lb0
            androidx.emoji2.text.e$j r12 = r10.f6858a     // Catch: java.lang.Throwable -> Lb0
            r8.<init>(r2, r12)     // Catch: java.lang.Throwable -> Lb0
            r2 = r10
            r3 = r11
            r7 = r15
            java.lang.Object r11 = r2.k(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> La4
            androidx.emoji2.text.q r11 = (androidx.emoji2.text.q) r11     // Catch: java.lang.Throwable -> La4
            if (r11 == 0) goto La7
            android.text.Spannable r11 = r11.b()     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto La3
            r12 = r3
            androidx.emoji2.text.n r12 = (androidx.emoji2.text.n) r12
            r12.d()
        La3:
            return r11
        La4:
            r0 = move-exception
        La5:
            r12 = r0
            goto Lba
        La7:
            if (r1 == 0) goto Laf
            r11 = r3
            androidx.emoji2.text.n r11 = (androidx.emoji2.text.n) r11
        Lac:
            r11.d()
        Laf:
            return r3
        Lb0:
            r0 = move-exception
            r3 = r11
            goto La5
        Lb3:
            if (r1 == 0) goto Lb9
            r11 = r3
            androidx.emoji2.text.n r11 = (androidx.emoji2.text.n) r11
            goto Lac
        Lb9:
            return r3
        Lba:
            if (r1 == 0) goto Lc2
            r11 = r3
            androidx.emoji2.text.n r11 = (androidx.emoji2.text.n) r11
            r11.d()
        Lc2:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.h.j(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class d implements c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f6865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f6866b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6867c = -1;

        d(int i11) {
            this.f6865a = i11;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean b(@NonNull CharSequence charSequence, int i11, int i12, o oVar) {
            int i13 = this.f6865a;
            if (i11 > i13 || i13 >= i12) {
                return i12 <= i13;
            }
            this.f6866b = i11;
            this.f6867c = i12;
            return false;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class e implements c<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f6868a;

        e(String str) {
            this.f6868a = str;
        }

        @Override // androidx.emoji2.text.h.c
        public boolean b(@NonNull CharSequence charSequence, int i11, int i12, o oVar) {
            if (!TextUtils.equals(charSequence.subSequence(i11, i12), this.f6868a)) {
                return true;
            }
            oVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.h.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e a() {
            return this;
        }
    }
}
