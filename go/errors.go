package cocomap

import "fmt"

// CocomapError SDK 错误。
type CocomapError struct {
	Message    string
	ErrorCode  string
	Meta       map[string]any
	StatusCode int
}

func (e *CocomapError) Error() string {
	if e.ErrorCode != "" {
		return fmt.Sprintf("%s (%s)", e.Message, e.ErrorCode)
	}
	return e.Message
}
