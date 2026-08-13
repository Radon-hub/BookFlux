package org.radon.reactivebookshop.common;

import java.util.List;

public class Page <T>{
    private final List<T> data;
    private final int page;
    private final int size;

    public Page(Builder<T> builder) {
        this.data = builder.data;
        this.page = builder.page;
        this.size = builder.size;
    }

    public static <T> Builder<T> builder(){
        return new Builder<T>();
    }

    public static class Builder<T>{
        private List<T> data;
        private int page;
        private int size;

        public Builder<T> setData(List<T> data){
            this.data = data;
            return this;
        }
        public Builder<T> setPage(int page){
            this.page = page;
            return this;
        }
        public Builder<T> setSize(int size){
            this.size = size;
            return this;
        }
        public Page<T> build(){
            return new Page<>(this);
        }

    }

    public List<T> getData() {
        return data;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }
}
