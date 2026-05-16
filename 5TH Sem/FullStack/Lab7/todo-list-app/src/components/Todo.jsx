import React, { useReducer } from 'react';
const initialState = {  input : '', tasks: [], nextId: 1 };

function reducer(state, action) {
  switch (action.type) {
    case 'SET_INPUT':
        return { ...state, input: action.payload };
    case 'ADD_TASK':
        const text = state.input.trim();
        if (text === '') return state;
        const newTask = { id: state.nextId, text, completed: false ,isEditing: false, editText: ''};
        return { ...state, tasks: [...state.tasks, newTask], input: '', nextId: state.nextId + 1 };
    case 'TOGGLE_EDIT':
        return {
            ...state,
            tasks: state.tasks.map((t) =>
                t.id === action.id ? { ...t, isEditing: !t.isEditing, editText: t.text } : t
            ),
        };
    case 'SET_EDIT_TEXT':
        return {
            ...state,
            tasks: state.tasks.map((t) =>
                t.id === action.id ? { ...t, editText: action.payload } : t
            ),
        };
    case 'SAVE_EDIT':
        return {
            ...state,
            tasks: state.tasks.map((t) => 
                t.id === action.id ? { ...t, text: t.editText.trim() || t.text, isEditing: false, editText: '' } : t
            ),
        };
    case 'TOGGLE_COMPLETE':
        return {
            ...state,
            tasks: state.tasks.map((t) =>
                t.id === action.id ? { ...t, completed: !t.completed } : t
            ),
        };
    case 'DELETE_TASK':
        return { ...state, tasks: state.tasks.filter((t) => t.id !== action.id) };
    default:
        return state;
  }
}

export default function Todo() {
    const [state, dispatch] = useReducer(reducer, {  input : '', tasks: [], nextId: 1 });
    const { input, tasks } = state;

    const handleEnterPress = (e) => {
        if(e.key === 'Enter'){
            dispatch({ type: 'ADD_TASK' });
        }
    }
    return (
        <div>
            <h1>Todo List</h1>
            <div>
                <input type="text" 
                placeholder='Enter your task'
                value={input}
                onChange={(e)=>dispatch({ type: 'SET_INPUT', payload: e.target.value })}
                onKeyDown={handleEnterPress}
                />
                <button onClick={(e)=> dispatch({type: 'ADD_TASK'})}>Add Task</button>
            </div>
            <table>
                <thead>
                    <th>Serial No.</th>
                    <th>Added Task</th>
                    <th>Edit Task</th>
                    <th>Complete/Delete</th>
                </thead>
                <tbody>
                    {tasks.length === 0 ? (
                        <tr>
                            <td colSpan="4">No tasks available</td>
                            </tr>
                            ):
                            tasks.map((task, index) => (
                                <tr key={task.id}>
                                    <td>{index + 1}</td>
                                    <td >
                                        {task.isEditing ? (
                                            <input
                                                type="text"
                                                value={task.editText}
                                                onChange={(e) =>
                                                    dispatch({ type: 'SET_EDIT_TEXT', id: task.id, payload: e.target.value })
                                                }
                                            />
                                        ) : (
                                            task.text
                                        )}
                                    </td>
                                    <td>
                                        {task.isEditing ? (
                                            <>

                                                <button
                                                    onClick={() => dispatch({ type: 'SAVE_EDIT', id: task.id })}
                                                >
                                                    Save
                                                </button>
                                            </>
                                        ) : (
                                            <button
                                                onClick={() => dispatch({ type: 'TOGGLE_EDIT', id: task.id })}
                                            >
                                                Edit
                                            </button>
                                        )}
                                    </td>
                                    <td>
                                        <button
                                            onClick={() => dispatch({ type: 'TOGGLE_COMPLETE', id: task.id })}
                                        >
                                            {task.completed ? 'Undo' : 'Complete'}
                                        </button>
                                        <button
                                            onClick={() => dispatch({ type: 'DELETE_TASK', id: task.id })}
                                        >
                                            Delete
                                        </button>
                                    </td>
                                </tr>
                            ))

                        }
                </tbody>
            </table>
        </div>
    )
}