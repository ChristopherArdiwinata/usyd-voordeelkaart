package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SuggestionsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class m0 extends s7.c implements View.OnClickListener {
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SearchView f3655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SearchableInfo f3656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f3657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f3658o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f3659p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f3660q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3661r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ColorStateList f3662x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f3663y;

    /* JADX INFO: compiled from: SuggestionsAdapter.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f3664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f3665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f3666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f3667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f3668e;

        public a(View view) {
            this.f3664a = (TextView) view.findViewById(R.id.text1);
            this.f3665b = (TextView) view.findViewById(R.id.text2);
            this.f3666c = (ImageView) view.findViewById(R.id.icon1);
            this.f3667d = (ImageView) view.findViewById(R.id.icon2);
            this.f3668e = (ImageView) view.findViewById(h0.f.f33196q);
        }
    }

    public m0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f3660q = false;
        this.f3661r = 1;
        this.f3663y = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.D = -1;
        this.E = -1;
        this.f3655l = searchView;
        this.f3656m = searchableInfo;
        this.f3659p = searchView.getSuggestionCommitIconResId();
        this.f3657n = context;
        this.f3658o = weakHashMap;
    }

    private void A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable j(String str) {
        Drawable.ConstantState constantState = this.f3658o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence k(CharSequence charSequence) {
        if (this.f3662x == null) {
            TypedValue typedValue = new TypedValue();
            this.f3657n.getTheme().resolveAttribute(h0.a.Q, typedValue, true);
            this.f3662x = this.f3657n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f3662x, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable l(ComponentName componentName) {
        PackageManager packageManager = this.f3657n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.w("SuggestionsAdapter", e11.toString());
            return null;
        }
    }

    private Drawable m(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f3658o.containsKey(strFlattenToShortString)) {
            Drawable drawableL = l(componentName);
            this.f3658o.put(strFlattenToShortString, drawableL != null ? drawableL.getConstantState() : null);
            return drawableL;
        }
        Drawable.ConstantState constantState = this.f3658o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f3657n.getResources());
    }

    public static String n(Cursor cursor, String str) {
        return v(cursor, cursor.getColumnIndex(str));
    }

    private Drawable o() {
        Drawable drawableM = m(this.f3656m.getSearchActivity());
        return drawableM != null ? drawableM : this.f3657n.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f3657n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    return drawableCreateFromStream;
                } catch (IOException e11) {
                    return drawableCreateFromStream;
                }
            } finally {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e112) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e112);
                }
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    private Drawable r(String str) {
        if (str == null || str.isEmpty() || com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2.equals(str)) {
            return null;
        }
        try {
            int i11 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f3657n.getPackageName() + "/" + i11;
            Drawable drawableJ = j(str2);
            if (drawableJ != null) {
                return drawableJ;
            }
            Drawable drawableF = b7.a.f(this.f3657n, i11);
            z(str2, drawableF);
            return drawableF;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableJ2 = j(str);
            if (drawableJ2 != null) {
                return drawableJ2;
            }
            Drawable drawableP = p(Uri.parse(str));
            z(str, drawableP);
            return drawableP;
        }
    }

    private Drawable s(Cursor cursor) {
        int i11 = this.C;
        if (i11 == -1) {
            return null;
        }
        Drawable drawableR = r(cursor.getString(i11));
        return drawableR != null ? drawableR : o();
    }

    private Drawable t(Cursor cursor) {
        int i11 = this.D;
        if (i11 == -1) {
            return null;
        }
        return r(cursor.getString(i11));
    }

    private static String v(Cursor cursor, int i11) {
        if (i11 == -1) {
            return null;
        }
        try {
            return cursor.getString(i11);
        } catch (Exception e11) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e11);
            return null;
        }
    }

    private void x(ImageView imageView, Drawable drawable, int i11) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i11);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f3658o.put(str, drawable.getConstantState());
        }
    }

    @Override // s7.a, s7.b.a
    public void a(Cursor cursor) {
        if (this.f3660q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f3663y = cursor.getColumnIndex("suggest_text_1");
                this.A = cursor.getColumnIndex("suggest_text_2");
                this.B = cursor.getColumnIndex("suggest_text_2_url");
                this.C = cursor.getColumnIndex("suggest_icon_1");
                this.D = cursor.getColumnIndex("suggest_icon_2");
                this.E = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e11) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e11);
        }
    }

    @Override // s7.b.a
    public Cursor b(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.f3655l.getVisibility() == 0 && this.f3655l.getWindowVisibility() == 0) {
            try {
                Cursor cursorU = u(this.f3656m, string, 50);
                if (cursorU != null) {
                    cursorU.getCount();
                    return cursorU;
                }
            } catch (RuntimeException e11) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e11);
            }
        }
        return null;
    }

    @Override // s7.a, s7.b.a
    public CharSequence convertToString(Cursor cursor) {
        String strN;
        String strN2;
        if (cursor == null) {
            return null;
        }
        String strN3 = n(cursor, "suggest_intent_query");
        if (strN3 != null) {
            return strN3;
        }
        if (this.f3656m.shouldRewriteQueryFromData() && (strN2 = n(cursor, "suggest_intent_data")) != null) {
            return strN2;
        }
        if (!this.f3656m.shouldRewriteQueryFromText() || (strN = n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strN;
    }

    @Override // s7.a
    public void d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i11 = this.E;
        int i12 = i11 != -1 ? cursor.getInt(i11) : 0;
        if (aVar.f3664a != null) {
            y(aVar.f3664a, v(cursor, this.f3663y));
        }
        if (aVar.f3665b != null) {
            String strV = v(cursor, this.B);
            CharSequence charSequenceK = strV != null ? k(strV) : v(cursor, this.A);
            if (TextUtils.isEmpty(charSequenceK)) {
                TextView textView = aVar.f3664a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f3664a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f3664a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f3664a.setMaxLines(1);
                }
            }
            y(aVar.f3665b, charSequenceK);
        }
        ImageView imageView = aVar.f3666c;
        if (imageView != null) {
            x(imageView, s(cursor), 4);
        }
        ImageView imageView2 = aVar.f3667d;
        if (imageView2 != null) {
            x(imageView2, t(cursor), 8);
        }
        int i13 = this.f3661r;
        if (i13 != 2 && (i13 != 1 || (i12 & 1) == 0)) {
            aVar.f3668e.setVisibility(8);
            return;
        }
        aVar.f3668e.setVisibility(0);
        aVar.f3668e.setTag(aVar.f3664a.getText());
        aVar.f3668e.setOnClickListener(this);
    }

    @Override // s7.c, s7.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewG = super.g(context, cursor, viewGroup);
        viewG.setTag(new a(viewG));
        ((ImageView) viewG.findViewById(h0.f.f33196q)).setImageResource(this.f3659p);
        return viewG;
    }

    @Override // s7.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i11, view, viewGroup);
        } catch (RuntimeException e11) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e11);
            View viewF = f(this.f3657n, c(), viewGroup);
            if (viewF != null) {
                ((a) viewF.getTag()).f3664a.setText(e11.toString());
            }
            return viewF;
        }
    }

    @Override // s7.a, android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i11, view, viewGroup);
        } catch (RuntimeException e11) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e11);
            View viewG = g(this.f3657n, c(), viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f3664a.setText(e11.toString());
            }
            return viewG;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        A(c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        A(c());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f3655l.S((CharSequence) tag);
        }
    }

    Drawable q(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f3657n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    Cursor u(SearchableInfo searchableInfo, String str, int i11) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i11 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i11));
        }
        return this.f3657n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public void w(int i11) {
        this.f3661r = i11;
    }
}
