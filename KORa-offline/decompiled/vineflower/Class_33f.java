public final class Class_33f {
    int var_48 = 0;
    private long var_85 = System.currentTimeMillis();

    public final void sub_1a() {
        long var1 = System.currentTimeMillis();
        this.var_48 = (int)((long)this.var_48 + (var1 - this.var_85)) / 2;
        this.var_85 = var1;
    }
}
