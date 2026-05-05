package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.b {

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    static final o f3299z2;
    final ImageView A;
    final ImageView B;
    final ImageView C;
    private final View D;
    private q E;
    private Rect F;
    private Rect H;
    private int[] L;
    private int[] M;
    private final ImageView N;
    private final Drawable Q;
    private final CharSequence W1;
    private m X1;
    private l Y1;
    View.OnFocusChangeListener Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private View.OnClickListener f3300a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private boolean f3301b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private boolean f3302c2;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private final int f3303d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    s7.a f3304d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private boolean f3305e2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private CharSequence f3306f2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private boolean f3307g2;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private boolean f3308h2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f3309i2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private boolean f3310j2;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private CharSequence f3311k2;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private CharSequence f3312l2;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private boolean f3313m2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private int f3314n2;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    SearchableInfo f3315o2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final SearchAutoComplete f3316p;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private Bundle f3317p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f3318q;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private final Runnable f3319q2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final View f3320r;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private Runnable f3321r2;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private final int f3322s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f3323s2;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private final View.OnClickListener f3324t2;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    View.OnKeyListener f3325u2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private final TextView.OnEditorActionListener f3326v2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f3327w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final View f3328x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private final Intent f3329x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f3330x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final ImageView f3331y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private final Intent f3332y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private TextWatcher f3333y2;

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f3334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SearchView f3335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f3336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Runnable f3337h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i11 = configuration.screenWidthDp;
            int i12 = configuration.screenHeightDp;
            if (i11 >= 960 && i12 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i11 < 600) {
                return (i11 < 640 || i12 < 480) ? 160 : 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f3299z2.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        boolean c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void d() {
            if (this.f3336g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f3336g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f3334e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f3336g) {
                removeCallbacks(this.f3337h);
                post(this.f3337h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z11, int i11, Rect rect) {
            super.onFocusChanged(z11, i11, rect);
            this.f3335f.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i11, KeyEvent keyEvent) {
            if (i11 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f3335f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i11, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z11) {
            super.onWindowFocusChanged(z11);
            if (z11 && this.f3335f.hasFocus() && getVisibility() == 0) {
                this.f3336g = true;
                if (SearchView.K(getContext())) {
                    b();
                }
            }
        }

        void setImeVisibility(boolean z11) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z11) {
                this.f3336g = false;
                removeCallbacks(this.f3337h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f3336g = true;
                    return;
                }
                this.f3336g = false;
                removeCallbacks(this.f3337h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f3335f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i11) {
            super.setThreshold(i11);
            this.f3334e = i11;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, h0.a.f33120q);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i11) {
            super(context, attributeSet, i11);
            this.f3337h = new a();
            this.f3334e = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.c0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s7.a aVar = SearchView.this.f3304d2;
            if (aVar instanceof m0) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z11) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.Z1;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z11);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            SearchView.this.z();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f3331y) {
                searchView.T();
                return;
            }
            if (view == searchView.B) {
                searchView.P();
                return;
            }
            if (view == searchView.A) {
                searchView.U();
            } else if (view == searchView.C) {
                searchView.Y();
            } else if (view == searchView.f3316p) {
                searchView.F();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f3315o2 == null) {
                return false;
            }
            if (searchView.f3316p.isPopupShowing() && SearchView.this.f3316p.getListSelection() != -1) {
                return SearchView.this.V(view, i11, keyEvent);
            }
            if (SearchView.this.f3316p.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i11 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.N(0, null, searchView2.f3316p.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            SearchView.this.Q(i11, 0, null);
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i11) {
            searchAutoComplete.setInputMethodMode(i11);
        }
    }

    public interface l {
        boolean onClose();
    }

    public interface m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public interface n {
    }

    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Method f3349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Method f3350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f3351c;

        o() {
            this.f3349a = null;
            this.f3350b = null;
            this.f3351c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f3349a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f3350b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f3351c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f3350b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f3349a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f3351c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    static class p extends u7.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f3352c;

        class a implements Parcelable.ClassLoaderCreator<p> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i11) {
                return new p[i11];
            }
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f3352c + "}";
        }

        @Override // u7.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeValue(Boolean.valueOf(this.f3352c));
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3352c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    private static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f3353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f3354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Rect f3355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Rect f3356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f3358f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f3357e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f3354b = new Rect();
            this.f3356d = new Rect();
            this.f3355c = new Rect();
            a(rect, rect2);
            this.f3353a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f3354b.set(rect);
            this.f3356d.set(rect);
            Rect rect3 = this.f3356d;
            int i11 = this.f3357e;
            rect3.inset(-i11, -i11);
            this.f3355c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z11;
            boolean z12;
            int x11 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z13 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z12 = this.f3358f;
                    if (z12 && !this.f3356d.contains(x11, y11)) {
                        z13 = z12;
                        z11 = false;
                    }
                } else {
                    if (action == 3) {
                        z12 = this.f3358f;
                        this.f3358f = false;
                    }
                    z11 = true;
                    z13 = false;
                }
                z13 = z12;
                z11 = true;
            } else if (this.f3354b.contains(x11, y11)) {
                this.f3358f = true;
                z11 = true;
            } else {
                z11 = true;
                z13 = false;
            }
            if (!z13) {
                return false;
            }
            if (!z11 || this.f3355c.contains(x11, y11)) {
                Rect rect = this.f3355c;
                motionEvent.setLocation(x11 - rect.left, y11 - rect.top);
            } else {
                motionEvent.setLocation(this.f3353a.getWidth() / 2, this.f3353a.getHeight() / 2);
            }
            return this.f3353a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f3299z2 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i11, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f3312l2);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f3317p2;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i11 != 0) {
            intent.putExtra("action_key", i11);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f3315o2.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i11, String str) {
        int position;
        String strN;
        try {
            String strN2 = m0.n(cursor, "suggest_intent_action");
            if (strN2 == null) {
                strN2 = this.f3315o2.getSuggestIntentAction();
            }
            if (strN2 == null) {
                strN2 = "android.intent.action.SEARCH";
            }
            String str2 = strN2;
            String strN3 = m0.n(cursor, "suggest_intent_data");
            if (strN3 == null) {
                strN3 = this.f3315o2.getSuggestIntentData();
            }
            if (strN3 != null && (strN = m0.n(cursor, "suggest_intent_data_id")) != null) {
                strN3 = strN3 + "/" + Uri.encode(strN);
            }
            return A(str2, strN3 == null ? null : Uri.parse(strN3), m0.n(cursor, "suggest_intent_extra_data"), m0.n(cursor, "suggest_intent_query"), i11, str);
        } catch (RuntimeException e11) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e11);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3317p2;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void E() {
        this.f3316p.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.L);
        getLocationInWindow(this.M);
        int[] iArr = this.L;
        int i11 = iArr[1];
        int[] iArr2 = this.M;
        int i12 = i11 - iArr2[1];
        int i13 = iArr[0] - iArr2[0];
        rect.set(i13, i12, view.getWidth() + i13, view.getHeight() + i12);
    }

    private CharSequence H(CharSequence charSequence) {
        if (!this.f3301b2 || this.Q == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f3316p.getTextSize()) * 1.25d);
        this.Q.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.Q), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean I() {
        SearchableInfo searchableInfo = this.f3315o2;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            Intent intent = this.f3315o2.getVoiceSearchLaunchWebSearch() ? this.f3329x1 : this.f3315o2.getVoiceSearchLaunchRecognizer() ? this.f3332y1 : null;
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, WXMediaMessage.THUMB_LENGTH_LIMIT) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean L() {
        return (this.f3305e2 || this.f3310j2) && !J();
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e11) {
            Log.e("SearchView", "Failed launch activity: " + intent, e11);
        }
    }

    private boolean O(int i11, int i12, String str) {
        Cursor cursorC = this.f3304d2.c();
        if (cursorC == null || !cursorC.moveToPosition(i11)) {
            return false;
        }
        M(B(cursorC, i12, str));
        return true;
    }

    private void Z() {
        post(this.f3319q2);
    }

    private void a0(int i11) {
        Editable text = this.f3316p.getText();
        Cursor cursorC = this.f3304d2.c();
        if (cursorC == null) {
            return;
        }
        if (!cursorC.moveToPosition(i11)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f3304d2.convertToString(cursorC);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    private void b0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f3316p.getText());
        this.B.setVisibility(!zIsEmpty || (this.f3301b2 && !this.f3313m2) ? 0 : 8);
        Drawable drawable = this.B.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void d0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f3316p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void e0() {
        this.f3316p.setThreshold(this.f3315o2.getSuggestThreshold());
        this.f3316p.setImeOptions(this.f3315o2.getImeOptions());
        int inputType = this.f3315o2.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f3315o2.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f3316p.setInputType(inputType);
        s7.a aVar = this.f3304d2;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f3315o2.getSuggestAuthority() != null) {
            m0 m0Var = new m0(getContext(), this, this.f3315o2, this.f3323s2);
            this.f3304d2 = m0Var;
            this.f3316p.setAdapter(m0Var);
            ((m0) this.f3304d2).w(this.f3307g2 ? 2 : 1);
        }
    }

    private void f0() {
        this.f3328x.setVisibility((L() && (this.A.getVisibility() == 0 || this.C.getVisibility() == 0)) ? 0 : 8);
    }

    private void g0(boolean z11) {
        this.A.setVisibility((this.f3305e2 && L() && hasFocus() && (z11 || !this.f3310j2)) ? 0 : 8);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(h0.d.f33145g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(h0.d.f33146h);
    }

    private void h0(boolean z11) {
        this.f3302c2 = z11;
        int i11 = 8;
        int i12 = z11 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f3316p.getText());
        this.f3331y.setVisibility(i12);
        g0(!zIsEmpty);
        this.f3318q.setVisibility(z11 ? 8 : 0);
        if (this.N.getDrawable() != null && !this.f3301b2) {
            i11 = 0;
        }
        this.N.setVisibility(i11);
        b0();
        i0(zIsEmpty);
        f0();
    }

    private void i0(boolean z11) {
        int i11 = 8;
        if (this.f3310j2 && !J() && z11) {
            this.A.setVisibility(8);
            i11 = 0;
        }
        this.C.setVisibility(i11);
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f3316p);
            return;
        }
        o oVar = f3299z2;
        oVar.b(this.f3316p);
        oVar.a(this.f3316p);
    }

    public boolean J() {
        return this.f3302c2;
    }

    void N(int i11, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i11, str));
    }

    void P() {
        if (!TextUtils.isEmpty(this.f3316p.getText())) {
            this.f3316p.setText("");
            this.f3316p.requestFocus();
            this.f3316p.setImeVisibility(true);
        } else if (this.f3301b2) {
            l lVar = this.Y1;
            if (lVar == null || !lVar.onClose()) {
                clearFocus();
                h0(true);
            }
        }
    }

    boolean Q(int i11, int i12, String str) {
        O(i11, 0, null);
        this.f3316p.setImeVisibility(false);
        E();
        return true;
    }

    boolean R(int i11) {
        a0(i11);
        return true;
    }

    protected void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        h0(false);
        this.f3316p.requestFocus();
        this.f3316p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f3300a2;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.f3316p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.X1;
        if (mVar == null || !mVar.onQueryTextSubmit(text.toString())) {
            if (this.f3315o2 != null) {
                N(0, null, text.toString());
            }
            this.f3316p.setImeVisibility(false);
            E();
        }
    }

    boolean V(View view, int i11, KeyEvent keyEvent) {
        if (this.f3315o2 != null && this.f3304d2 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i11 == 66 || i11 == 84 || i11 == 61) {
                return Q(this.f3316p.getListSelection(), 0, null);
            }
            if (i11 == 21 || i11 == 22) {
                this.f3316p.setSelection(i11 == 21 ? 0 : this.f3316p.length());
                this.f3316p.setListSelection(0);
                this.f3316p.clearListSelection();
                this.f3316p.b();
                return true;
            }
            if (i11 == 19) {
                this.f3316p.getListSelection();
                return false;
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.f3316p.getText();
        this.f3312l2 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        g0(!zIsEmpty);
        i0(zIsEmpty);
        b0();
        f0();
        if (this.X1 != null && !TextUtils.equals(charSequence, this.f3311k2)) {
            this.X1.onQueryTextChange(charSequence.toString());
        }
        this.f3311k2 = charSequence.toString();
    }

    void X() {
        h0(J());
        Z();
        if (this.f3316p.hasFocus()) {
            F();
        }
    }

    void Y() {
        SearchableInfo searchableInfo = this.f3315o2;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(D(this.f3329x1, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(C(this.f3332y1, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    void c0() {
        int[] iArr = this.f3316p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f3320r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f3328x.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f3308h2 = true;
        super.clearFocus();
        this.f3316p.clearFocus();
        this.f3316p.setImeVisibility(false);
        this.f3308h2 = false;
    }

    public int getImeOptions() {
        return this.f3316p.getImeOptions();
    }

    public int getInputType() {
        return this.f3316p.getInputType();
    }

    public int getMaxWidth() {
        return this.f3309i2;
    }

    public CharSequence getQuery() {
        return this.f3316p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f3306f2;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f3315o2;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.W1 : getContext().getText(this.f3315o2.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f3322s1;
    }

    int getSuggestionRowLayout() {
        return this.f3303d1;
    }

    public s7.a getSuggestionsAdapter() {
        return this.f3304d2;
    }

    @Override // androidx.appcompat.view.b
    public void onActionViewCollapsed() {
        setQuery("", false);
        clearFocus();
        h0(true);
        this.f3316p.setImeOptions(this.f3314n2);
        this.f3313m2 = false;
    }

    @Override // androidx.appcompat.view.b
    public void onActionViewExpanded() {
        if (this.f3313m2) {
            return;
        }
        this.f3313m2 = true;
        int imeOptions = this.f3316p.getImeOptions();
        this.f3314n2 = imeOptions;
        this.f3316p.setImeOptions(imeOptions | 33554432);
        this.f3316p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f3319q2);
        post(this.f3321r2);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            G(this.f3316p, this.F);
            Rect rect = this.H;
            Rect rect2 = this.F;
            rect.set(rect2.left, 0, rect2.right, i14 - i12);
            q qVar = this.E;
            if (qVar != null) {
                qVar.a(this.H, this.F);
                return;
            }
            q qVar2 = new q(this.H, this.F, this.f3316p);
            this.E = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i11, int i12) {
        int i13;
        if (J()) {
            super.onMeasure(i11, i12);
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == Integer.MIN_VALUE) {
            int i14 = this.f3309i2;
            size = i14 > 0 ? Math.min(i14, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f3309i2;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i13 = this.f3309i2) > 0) {
            size = Math.min(i13, size);
        }
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, WXVideoFileObject.FILE_SIZE_LIMIT), View.MeasureSpec.makeMeasureSpec(size2, WXVideoFileObject.FILE_SIZE_LIMIT));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.a());
        h0(pVar.f3352c);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f3352c = J();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z11) {
        super.onWindowFocusChanged(z11);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i11, Rect rect) {
        if (this.f3308h2 || !isFocusable()) {
            return false;
        }
        if (J()) {
            return super.requestFocus(i11, rect);
        }
        boolean zRequestFocus = this.f3316p.requestFocus(i11, rect);
        if (zRequestFocus) {
            h0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f3317p2 = bundle;
    }

    public void setIconified(boolean z11) {
        if (z11) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z11) {
        if (this.f3301b2 == z11) {
            return;
        }
        this.f3301b2 = z11;
        h0(z11);
        d0();
    }

    public void setImeOptions(int i11) {
        this.f3316p.setImeOptions(i11);
    }

    public void setInputType(int i11) {
        this.f3316p.setInputType(i11);
    }

    public void setMaxWidth(int i11) {
        this.f3309i2 = i11;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.Y1 = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.Z1 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.X1 = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f3300a2 = onClickListener;
    }

    public void setQuery(CharSequence charSequence, boolean z11) {
        this.f3316p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f3316p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f3312l2 = charSequence;
        }
        if (!z11 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        U();
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f3306f2 = charSequence;
        d0();
    }

    public void setQueryRefinementEnabled(boolean z11) {
        this.f3307g2 = z11;
        s7.a aVar = this.f3304d2;
        if (aVar instanceof m0) {
            ((m0) aVar).w(z11 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f3315o2 = searchableInfo;
        if (searchableInfo != null) {
            e0();
            d0();
        }
        boolean zI = I();
        this.f3310j2 = zI;
        if (zI) {
            this.f3316p.setPrivateImeOptions("nm");
        }
        h0(J());
    }

    public void setSubmitButtonEnabled(boolean z11) {
        this.f3305e2 = z11;
        h0(J());
    }

    public void setSuggestionsAdapter(s7.a aVar) {
        this.f3304d2 = aVar;
        this.f3316p.setAdapter(aVar);
    }

    void z() {
        if (this.D.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f3320r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zB = d1.b(this);
            int dimensionPixelSize = this.f3301b2 ? resources.getDimensionPixelSize(h0.d.f33143e) + resources.getDimensionPixelSize(h0.d.f33144f) : 0;
            this.f3316p.getDropDownBackground().getPadding(rect);
            this.f3316p.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f3316p.setDropDownWidth((((this.D.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, h0.a.M);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.F = new Rect();
        this.H = new Rect();
        this.L = new int[2];
        this.M = new int[2];
        this.f3319q2 = new b();
        this.f3321r2 = new c();
        this.f3323s2 = new WeakHashMap<>();
        f fVar = new f();
        this.f3324t2 = fVar;
        this.f3325u2 = new g();
        h hVar = new h();
        this.f3326v2 = hVar;
        i iVar = new i();
        this.f3327w2 = iVar;
        j jVar = new j();
        this.f3330x2 = jVar;
        this.f3333y2 = new a();
        int[] iArr = h0.j.f33321n2;
        s0 s0VarV = s0.v(context, attributeSet, iArr, i11, 0);
        ViewCompat.h0(this, context, iArr, attributeSet, s0VarV.r(), i11, 0);
        LayoutInflater.from(context).inflate(s0VarV.n(h0.j.f33371x2, h0.g.f33223r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(h0.f.D);
        this.f3316p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f3318q = findViewById(h0.f.f33205z);
        View viewFindViewById = findViewById(h0.f.C);
        this.f3320r = viewFindViewById;
        View viewFindViewById2 = findViewById(h0.f.J);
        this.f3328x = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(h0.f.f33203x);
        this.f3331y = imageView;
        ImageView imageView2 = (ImageView) findViewById(h0.f.A);
        this.A = imageView2;
        ImageView imageView3 = (ImageView) findViewById(h0.f.f33204y);
        this.B = imageView3;
        ImageView imageView4 = (ImageView) findViewById(h0.f.E);
        this.C = imageView4;
        ImageView imageView5 = (ImageView) findViewById(h0.f.B);
        this.N = imageView5;
        ViewCompat.m0(viewFindViewById, s0VarV.g(h0.j.f33376y2));
        ViewCompat.m0(viewFindViewById2, s0VarV.g(h0.j.C2));
        int i12 = h0.j.B2;
        imageView.setImageDrawable(s0VarV.g(i12));
        imageView2.setImageDrawable(s0VarV.g(h0.j.f33361v2));
        imageView3.setImageDrawable(s0VarV.g(h0.j.f33346s2));
        imageView4.setImageDrawable(s0VarV.g(h0.j.E2));
        imageView5.setImageDrawable(s0VarV.g(i12));
        this.Q = s0VarV.g(h0.j.A2);
        x0.a(imageView, getResources().getString(h0.h.f33239n));
        this.f3303d1 = s0VarV.n(h0.j.D2, h0.g.f33222q);
        this.f3322s1 = s0VarV.n(h0.j.f33351t2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f3333y2);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f3325u2);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(s0VarV.a(h0.j.f33366w2, true));
        int iF = s0VarV.f(h0.j.f33331p2, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.W1 = s0VarV.p(h0.j.f33356u2);
        this.f3306f2 = s0VarV.p(h0.j.f33381z2);
        int iK = s0VarV.k(h0.j.f33341r2, -1);
        if (iK != -1) {
            setImeOptions(iK);
        }
        int iK2 = s0VarV.k(h0.j.f33336q2, -1);
        if (iK2 != -1) {
            setInputType(iK2);
        }
        setFocusable(s0VarV.a(h0.j.f33326o2, true));
        s0VarV.x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f3329x1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f3332y1 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.D = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        h0(this.f3301b2);
        d0();
    }

    private void setQuery(CharSequence charSequence) {
        this.f3316p.setText(charSequence);
        this.f3316p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            SearchView.this.W(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i11, long j11) {
            SearchView.this.R(i11);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnSuggestionListener(n nVar) {
    }
}
