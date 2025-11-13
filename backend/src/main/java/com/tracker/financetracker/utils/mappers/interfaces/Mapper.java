package com.tracker.financetracker.utils.mappers.interfaces;

@FunctionalInterface
public interface Mapper<T, N> {
    public N map(T t);
}
