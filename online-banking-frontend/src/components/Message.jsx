export function ErrorMessage({ message }) {
    if (!message) return null;

    return (
        <div className="alert alert-danger" role="alert">
            {message}
        </div>
    );
}

export function SuccessMessage({ message }) {
    if (!message) return null;

    return (
        <div className="alert alert-success" role="alert">
            {message}
        </div>
    );
}

export function Loading({ message = "Loading..." }) {
    return (
        <div className="text-center my-4">
            <div
                className="spinner-border text-primary"
                role="status"
            >
                <span className="visually-hidden">
                    Loading...
                </span>
            </div>

            <p className="mt-2">{message}</p>
        </div>
    );
}