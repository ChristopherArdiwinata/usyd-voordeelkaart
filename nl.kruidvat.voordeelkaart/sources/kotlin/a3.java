package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KeyCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b8\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9¨\u0006:"}, d2 = {"Lc3/a3;", "", "", "editsText", "<init>", "(Ljava/lang/String;IZ)V", "Z", "b", "()Z", "LEFT_CHAR", "RIGHT_CHAR", "RIGHT_WORD", "LEFT_WORD", "NEXT_PARAGRAPH", "PREV_PARAGRAPH", "LINE_START", "LINE_END", "LINE_LEFT", "LINE_RIGHT", "UP", "DOWN", "CENTER", "PAGE_UP", "PAGE_DOWN", "HOME", "END", "COPY", "PASTE", "CUT", "DELETE_PREV_CHAR", "DELETE_NEXT_CHAR", "DELETE_PREV_WORD", "DELETE_NEXT_WORD", "DELETE_FROM_LINE_START", "DELETE_TO_LINE_END", "SELECT_ALL", "SELECT_LEFT_CHAR", "SELECT_RIGHT_CHAR", "SELECT_UP", "SELECT_DOWN", "SELECT_PAGE_UP", "SELECT_PAGE_DOWN", "SELECT_HOME", "SELECT_END", "SELECT_LEFT_WORD", "SELECT_RIGHT_WORD", "SELECT_NEXT_PARAGRAPH", "SELECT_PREV_PARAGRAPH", "SELECT_LINE_START", "SELECT_LINE_END", "SELECT_LINE_LEFT", "SELECT_LINE_RIGHT", "DESELECT", "NEW_LINE", "TAB", "UNDO", "REDO", "CHARACTER_PALETTE", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ a3[] $VALUES;
    private final boolean editsText;
    public static final a3 LEFT_CHAR = new a3("LEFT_CHAR", 0, false);
    public static final a3 RIGHT_CHAR = new a3("RIGHT_CHAR", 1, false);
    public static final a3 RIGHT_WORD = new a3("RIGHT_WORD", 2, false);
    public static final a3 LEFT_WORD = new a3("LEFT_WORD", 3, false);
    public static final a3 NEXT_PARAGRAPH = new a3("NEXT_PARAGRAPH", 4, false);
    public static final a3 PREV_PARAGRAPH = new a3("PREV_PARAGRAPH", 5, false);
    public static final a3 LINE_START = new a3("LINE_START", 6, false);
    public static final a3 LINE_END = new a3("LINE_END", 7, false);
    public static final a3 LINE_LEFT = new a3("LINE_LEFT", 8, false);
    public static final a3 LINE_RIGHT = new a3("LINE_RIGHT", 9, false);
    public static final a3 UP = new a3("UP", 10, false);
    public static final a3 DOWN = new a3("DOWN", 11, false);
    public static final a3 CENTER = new a3("CENTER", 12, false);
    public static final a3 PAGE_UP = new a3("PAGE_UP", 13, false);
    public static final a3 PAGE_DOWN = new a3("PAGE_DOWN", 14, false);
    public static final a3 HOME = new a3("HOME", 15, false);
    public static final a3 END = new a3("END", 16, false);
    public static final a3 COPY = new a3("COPY", 17, false);
    public static final a3 PASTE = new a3("PASTE", 18, true);
    public static final a3 CUT = new a3("CUT", 19, true);
    public static final a3 DELETE_PREV_CHAR = new a3("DELETE_PREV_CHAR", 20, true);
    public static final a3 DELETE_NEXT_CHAR = new a3("DELETE_NEXT_CHAR", 21, true);
    public static final a3 DELETE_PREV_WORD = new a3("DELETE_PREV_WORD", 22, true);
    public static final a3 DELETE_NEXT_WORD = new a3("DELETE_NEXT_WORD", 23, true);
    public static final a3 DELETE_FROM_LINE_START = new a3("DELETE_FROM_LINE_START", 24, true);
    public static final a3 DELETE_TO_LINE_END = new a3("DELETE_TO_LINE_END", 25, true);
    public static final a3 SELECT_ALL = new a3("SELECT_ALL", 26, false);
    public static final a3 SELECT_LEFT_CHAR = new a3("SELECT_LEFT_CHAR", 27, false);
    public static final a3 SELECT_RIGHT_CHAR = new a3("SELECT_RIGHT_CHAR", 28, false);
    public static final a3 SELECT_UP = new a3("SELECT_UP", 29, false);
    public static final a3 SELECT_DOWN = new a3("SELECT_DOWN", 30, false);
    public static final a3 SELECT_PAGE_UP = new a3("SELECT_PAGE_UP", 31, false);
    public static final a3 SELECT_PAGE_DOWN = new a3("SELECT_PAGE_DOWN", 32, false);
    public static final a3 SELECT_HOME = new a3("SELECT_HOME", 33, false);
    public static final a3 SELECT_END = new a3("SELECT_END", 34, false);
    public static final a3 SELECT_LEFT_WORD = new a3("SELECT_LEFT_WORD", 35, false);
    public static final a3 SELECT_RIGHT_WORD = new a3("SELECT_RIGHT_WORD", 36, false);
    public static final a3 SELECT_NEXT_PARAGRAPH = new a3("SELECT_NEXT_PARAGRAPH", 37, false);
    public static final a3 SELECT_PREV_PARAGRAPH = new a3("SELECT_PREV_PARAGRAPH", 38, false);
    public static final a3 SELECT_LINE_START = new a3("SELECT_LINE_START", 39, false);
    public static final a3 SELECT_LINE_END = new a3("SELECT_LINE_END", 40, false);
    public static final a3 SELECT_LINE_LEFT = new a3("SELECT_LINE_LEFT", 41, false);
    public static final a3 SELECT_LINE_RIGHT = new a3("SELECT_LINE_RIGHT", 42, false);
    public static final a3 DESELECT = new a3("DESELECT", 43, false);
    public static final a3 NEW_LINE = new a3("NEW_LINE", 44, true);
    public static final a3 TAB = new a3("TAB", 45, true);
    public static final a3 UNDO = new a3("UNDO", 46, true);
    public static final a3 REDO = new a3("REDO", 47, true);
    public static final a3 CHARACTER_PALETTE = new a3("CHARACTER_PALETTE", 48, true);

    static {
        a3[] a3VarArrA = a();
        $VALUES = a3VarArrA;
        $ENTRIES = b.a(a3VarArrA);
    }

    private a3(String str, int i11, boolean z11) {
        this.editsText = z11;
    }

    private static final /* synthetic */ a3[] a() {
        return new a3[]{LEFT_CHAR, RIGHT_CHAR, RIGHT_WORD, LEFT_WORD, NEXT_PARAGRAPH, PREV_PARAGRAPH, LINE_START, LINE_END, LINE_LEFT, LINE_RIGHT, UP, DOWN, CENTER, PAGE_UP, PAGE_DOWN, HOME, END, COPY, PASTE, CUT, DELETE_PREV_CHAR, DELETE_NEXT_CHAR, DELETE_PREV_WORD, DELETE_NEXT_WORD, DELETE_FROM_LINE_START, DELETE_TO_LINE_END, SELECT_ALL, SELECT_LEFT_CHAR, SELECT_RIGHT_CHAR, SELECT_UP, SELECT_DOWN, SELECT_PAGE_UP, SELECT_PAGE_DOWN, SELECT_HOME, SELECT_END, SELECT_LEFT_WORD, SELECT_RIGHT_WORD, SELECT_NEXT_PARAGRAPH, SELECT_PREV_PARAGRAPH, SELECT_LINE_START, SELECT_LINE_END, SELECT_LINE_LEFT, SELECT_LINE_RIGHT, DESELECT, NEW_LINE, TAB, UNDO, REDO, CHARACTER_PALETTE};
    }

    public static a3 valueOf(String str) {
        return (a3) Enum.valueOf(a3.class, str);
    }

    public static a3[] values() {
        return (a3[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEditsText() {
        return this.editsText;
    }
}
