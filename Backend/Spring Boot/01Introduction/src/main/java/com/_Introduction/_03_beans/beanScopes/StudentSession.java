package com._Introduction._03_beans.beanScopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(scopeName = "SessionScope")
public class StudentSession {
}
